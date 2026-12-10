package com.example.petpal.mvc;


import com.example.petpal.dto.*;
import com.example.petpal.repository.*;
import com.example.petpal.entity.*;
import com.example.petpal.model.*;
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
    private final ReviewRepository reviewRepository;
    private final ProviderService providerService;

    public CustomerUiController(
            CustomerService customerService,
            PetService petService,
            BookingService bookingService,
            ReviewService reviewService,
            ReviewRepository reviewRepository,
            CustomerRepository customerRepository,
            ProviderService providerService) {
        this.customerService = customerService;
        this.petService = petService;
        this.bookingService = bookingService;
        this.reviewService = reviewService;
        this.reviewRepository = reviewRepository;
        this.customerRepository = customerRepository;
        this.providerService = providerService;
    }


    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long customerId = UiSession.requireId(session, "customer");
        model.addAttribute("customer", customerService.getProfile(customerId));
        model.addAttribute("bookings", bookingService.listForCustomer(customerId));
        model.addAttribute("upcomingBookings", bookingService.listUpcomingForCustomer(customerId));
        model.addAttribute("completedBookings", bookingService.listPastForCustomer(customerId));
        //model.addAttribute("bookings", List.of());    // testing purposes
        return "customer/dashboard";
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

    @PostMapping("/add-pet")
    public String addPet(HttpSession session, @Valid PetRegistrationRequest request, @SessionAttribute("loggedInCustomer") Customer customer) {
        petService.register(customer, request);
        return "redirect:/customer/profile";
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

    @PostMapping("/pets/{petId}/delete")
    public String deletePet(HttpSession session, @PathVariable Long petId) {
    Long customerId = UiSession.requireId(session, "customer");
    petService.delete(customerId, petId);
    return "redirect:/customer/profile";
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
        // check if the service is both completed and unreviewed
        if (!"COMPLETED".equalsIgnoreCase(booking.status()) || booking.reviewed()) {
            return "redirect:/customer/dashboard";
        }
        model.addAttribute("booking", booking);
        return "customer/leave-review";
    }

    @PostMapping("/bookings/{bookingId}/review")
    public String submitReview(HttpSession session, @PathVariable Long bookingId, @Valid ReviewRequest request) {
        Long customerId = UiSession.requireId(session, "customer");
        reviewService.create(customerId, bookingId, request);
        return "redirect:/customer/dashboard";
    }

    @GetMapping("/providers/{providerId}")
    public String viewProvider(HttpSession session, @PathVariable Long providerId, Model model) {
        UiSession.requireId(session, "customer");
        Provider provider = providerService.getProviderById(providerId);
        List<Review> reviews = reviewRepository.findByProviderIdWithReplies(providerId);
        model.addAttribute("providers", provider);
        model.addAttribute("reviews", reviews);
        return "provider/provider";
    }


}