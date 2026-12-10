package com.example.petpal.mvc;


import com.example.petpal.dto.*;
import com.example.petpal.repository.*;
import com.example.petpal.model.Provider;
import com.example.petpal.model.Review;
import com.example.petpal.entity.*;
import com.example.petpal.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/customer")
public class CustomerUiController {

    private final CustomerService customerService;
    private final PetService petService;
    private final BookingService bookingService;
    private final CustomerRepository customerRepository;
    private final ReviewService reviewService;
    private final ProviderService providerService;
    private final ReviewRepository reviewRepository;
    private final ServiceManagementService serviceManagementService;

    public CustomerUiController(
            CustomerService customerService,
            PetService petService,
            BookingService bookingService,
            CustomerRepository customerRepository,
            ReviewService reviewService,
            ProviderService providerService,
            ReviewRepository reviewRepository,
            ServiceManagementService serviceManagementService) {
        this.customerService = customerService;
        this.petService = petService;
        this.bookingService = bookingService;
        this.customerRepository = customerRepository;
        this.reviewService = reviewService;
        this.providerService = providerService;
        this.reviewRepository = reviewRepository;
        this.serviceManagementService = serviceManagementService;
    }


    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        model.addAttribute("customer", customerService.getProfile(customerId));
        List<BookingServiceResponse> bookings = bookingService.listForCustomer(customerId);
        model.addAttribute("upcomingBookings",
                bookings.stream().filter(b -> "BOOKED".equalsIgnoreCase(b.status())).toList());
        model.addAttribute("completedBookings",
                bookings.stream().filter(b -> "COMPLETED".equalsIgnoreCase(b.status())).toList());
        model.addAttribute("providers", providerService.getAllProviders());
        return "customer/dashboard";
    }

    @GetMapping("/providers/{providerId}")
    public String viewProvider(HttpSession session, @PathVariable Long providerId, Model model) {
        UiSession.requireId(session, "customer");
        Provider provider = providerService.getProviderById(providerId);
        List<Review> reviews = reviewRepository.findByProviderIdWithReplies(providerId);
        model.addAttribute("provider", provider);
        model.addAttribute("reviews", reviews);
        return "provider/provider";
    }

    @GetMapping("/providers/{providerId}/book")
    public String showBookingForm(HttpSession session, @PathVariable Long providerId, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        model.addAttribute("provider", providerService.getProviderById(providerId));
        model.addAttribute("services", serviceManagementService.listForProvider(providerId));
        model.addAttribute("timeslots", bookingService.listAvailableTimeslots(providerId));
        model.addAttribute("pets", customerService.getProfile(customerId).pets());
        return "customer/book-service";
    }

    @PostMapping("/providers/{providerId}/book")
    public String bookService(HttpSession session, @PathVariable Long providerId,
                              @RequestParam Long petId, @Valid BookingRequest request,
                              RedirectAttributes redirectAttributes) {
        Long customerId = UiSession.requireId(session, "customer");
        try {
            bookingService.book(customerId, petId, request);
        } catch (ConflictException | NotFoundException | BadRequestException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/customer/providers/" + providerId + "/book";
        }
        return "redirect:/customer/dashboard";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        model.addAttribute("customer",
                customerService.getProfile(UiSession.requireId(session, "customer")));
        return "customer/profile";
    }

    @GetMapping("/edit-details")
    public String editDetails(HttpSession session, Model model) {
        model.addAttribute("customer",
                customerService.getProfile(UiSession.requireId(session, "customer")));
        return "customer/edit-details";
    }

    @PostMapping("/edit-details")
    public String updateDetails(HttpSession session, @Valid CustomerUpdateRequest request) {
        customerService.updateProfile(
        UiSession.requireId(session, "customer"), request);
        return "redirect:/customer/profile";
    }

    @GetMapping("/add-pet")
    public String showAddPetForm(HttpSession session, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        model.addAttribute("customer", customerService.getProfile(customerId));
        return "customer/add-pet";
    }

    @GetMapping("/pets/{petId}/profile")
    public String petProfile(HttpSession session, @PathVariable Long petId, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        model.addAttribute("pet", petService.getOwnedProfile(customerId, petId));
        return "customer/pet-profile";
    }

    @GetMapping("/pets/{petId}/edit")
    public String showEditPetForm(HttpSession session, @PathVariable Long petId, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        model.addAttribute("pet", petService.getOwnedProfile(customerId, petId));
        return "customer/edit-pet";
    }

    @PostMapping("/pets/{petId}/edit")
    public String updatePet(HttpSession session, @PathVariable Long petId, @Valid PetUpdateRequest request) {
        Long customerId = UiSession.requireId(session, "customer");
        petService.updateOwnedProfile(customerId, petId, request);
        return "redirect:/customer/pets/" + petId + "/profile";
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    public String cancelBooking(HttpSession session, @PathVariable Long bookingId) {
        Long customerId = UiSession.requireId(session, "customer");
        bookingService.cancel(customerId, bookingId);
        return "redirect:/customer/dashboard";
    }

    @GetMapping("/bookings/{bookingId}/review")
    public String showReviewForm(HttpSession session, @PathVariable Long bookingId, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        BookingServiceResponse booking = bookingService.getForCustomer(customerId, bookingId);

        if (!"COMPLETED".equalsIgnoreCase(booking.status())) {
            return "redirect:/customer/dashboard";
        }
        model.addAttribute("booking", booking);
        model.addAttribute("editing", booking.reviewed());

        if (booking.reviewed()) {
            model.addAttribute("review", reviewService.getForBooking(customerId, bookingId));
        }
        return "customer/leave-review";
    }

    @PostMapping("/bookings/{bookingId}/review")
    public String submitReview(HttpSession session, @PathVariable Long bookingId, @Valid ReviewRequest request) {
        Long customerId = UiSession.requireId(session, "customer");
        reviewService.create(customerId, bookingId, request);
        return "redirect:/customer/dashboard";
    }

    @PostMapping("/bookings/{bookingId}/review/edit")
    public String editReview(HttpSession session, @PathVariable Long bookingId, @Valid ReviewRequest request) {
        Long customerId = UiSession.requireId(session, "customer");
        reviewService.update(customerId, bookingId, request);
        return "redirect:/customer/dashboard";
    }

    @PostMapping("/pets/{petId}/delete")
    public String deletePet(HttpSession session, @PathVariable Long petId) {
        Long customerId = UiSession.requireId(session, "customer");
        petService.delete(customerId, petId);
        return "redirect:/customer/profile";
    }

    @PostMapping("/add-pet")
    public String addPet(HttpSession session, @Valid PetRegistrationRequest request) {
        Long customerId = UiSession.requireId(session, "customer");
        petService.register(customerService.findCustomer(customerId), request);
        return "redirect:/customer/profile";
    }

}