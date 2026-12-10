package com.example.petpal.controller;

import com.example.petpal.model.Provider;
import com.example.petpal.model.Review;
import com.example.petpal.model.ReviewReply;
import com.example.petpal.repository.CustomerRepository;
import com.example.petpal.repository.ProviderRepository;
import com.example.petpal.repository.ReviewReplyRepository;
import com.example.petpal.repository.ReviewRepository;
import com.example.petpal.service.*;
import com.example.petpal.mvc.*;
import com.example.petpal.dto.*;
import com.example.petpal.entity.*;

import jakarta.servlet.http.HttpSession; // Use javax.servlet.http.HttpSession if on Spring Boot 2.x
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    private final ProviderRepository providerRepository;
    private final CustomerRepository customerRepository;
    private final ProviderService providerService;
    private final CustomerService customerService;
    private final BookingService bookingService;
    private final ReviewRepository reviewRepository;
    private final ReviewReplyRepository reviewReplyRepository;

    public HomeController(ProviderRepository providerRepository,
                          CustomerRepository customerRepository,
                          ProviderService providerService,
                          CustomerService customerService,
                          BookingService bookingService,
                          ReviewRepository reviewRepository,
                          ReviewReplyRepository reviewReplyRepository) {
        this.providerRepository = providerRepository;
        this.customerRepository = customerRepository;
        this.providerService = providerService;
        this.customerService = customerService;
        this.bookingService = bookingService;
        this.reviewRepository = reviewRepository;
        this.reviewReplyRepository = reviewReplyRepository;
    }

    @GetMapping("/")
    public String home() {
        return "homepage";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/customer/register")
    public String showCustomerRegister() {
        return "customer/register";
    }

    @PostMapping("/customer/register")
    public String createCustomer(@Valid CustomerRegistrationRequest request, BindingResult bindingResult,
                                 @RequestParam(required = false) List<String> petName,
                                 @RequestParam(required = false) List<String> breed,
                                 @RequestParam(required = false) List<String> age,
                                 @RequestParam(required = false) List<String> weight,
                                 HttpSession session, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            FieldError fe = bindingResult.getFieldError();
            String message = fe == null ? "Please check the form and try again."
                    : fe.getField() + ": " + fe.getDefaultMessage();
            redirectAttributes.addFlashAttribute("error", message);
            return "redirect:/customer/register";
        }
        try {
            List<PetDetails> pets = readPets(petName, breed, age, weight);
            CustomerResponse customer = customerService.registerWithPets(request, pets);
            session.setAttribute("userId", customer.id());
            session.setAttribute("userRole", "customer");
            session.setAttribute("loggedInCustomer", customer);
            return "redirect:/customer/dashboard";
        } catch (ConflictException | BadRequestException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/customer/register";
        }
    }

    private List<PetDetails> readPets(List<String> names, List<String> breeds,
                                      List<String> ages, List<String> weights) {
        int count = names == null ? 0 : names.size();
        if (count == 0) {
            return List.of();
        }
        if (breeds == null || ages == null || weights == null
                || breeds.size() != count || ages.size() != count || weights.size() != count) {
            throw new BadRequestException("Please fill in every field for each pet.");
        }
        List<PetDetails> pets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            try {
                pets.add(new PetDetails(names.get(i), breeds.get(i),
                        Integer.parseInt(ages.get(i).trim()), Integer.parseInt(weights.get(i).trim())));
            } catch (NumberFormatException e) {
                throw new BadRequestException("Pet " + (i + 1) + ": age and weight must be whole numbers.");
            }
        }
        return pets;
    }

    @GetMapping("/provider/register")
    public String showProviderRegister() {
        return "provider/register";
    }

    @GetMapping("/provider/dashboard")
    public String showProviderDashboard(HttpSession session, Model model) {
        Provider provider = (Provider) session.getAttribute("loggedInProvider");

        if (provider == null) {
            return "redirect:/login";
        }

        model.addAttribute("provider", provider);
        model.addAttribute("isLoggedIn", true);
        return "provider/dashboard";
    }

    @Autowired
    private BookingService BookingService;

    @GetMapping("/provider/appointments")
    public String showProviderAppointments(HttpSession session, Model model) {
        Provider provider = (Provider) session.getAttribute("loggedInProvider");
        if (provider == null) {
            return "redirect:/login";
        }

        List<BookingServiceResponse> appointments = bookingService.listForProvider(provider.getId());
        model.addAttribute("provider", provider);
        model.addAttribute("appointments", appointments);
        model.addAttribute("isLoggedIn", true);
        return "provider/appointments"; // templates/provider/appointments.ftlh
    }

    @PostMapping("/provider/appointments/{bookingId}/complete")
    public String completeProviderAppointment(@PathVariable Long bookingId,
                                              HttpSession session,
                                              RedirectAttributes redirectAttributes) {
        Provider provider = (Provider) session.getAttribute("loggedInProvider");

        if (provider == null) {
            return "redirect:/login";
        }

        try {
            bookingService.markCompleted(provider.getId(), bookingId);
            redirectAttributes.addFlashAttribute("message", "Appointment marked as completed.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/provider/appointments";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // Backend Endpoints for database

    @PostMapping("/provider/login")
    public String loginProvider(@RequestParam String email,
                                @RequestParam String password,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Optional<Provider> providerOpt = providerRepository.findByEmail(email);

        if (providerOpt.isPresent()) {
            Provider provider = providerOpt.get();
            if (provider.getPassword().equals(password)) {
                session.setAttribute("loggedInProvider", provider);
                session.setAttribute("userId", provider.getId());
                session.setAttribute("userRole", "provider");
                return "redirect:/provider/dashboard";
            }
        }

        redirectAttributes.addFlashAttribute("error", "Invalid email or password for service provider account.");
        return "redirect:/login";
    }

    @PostMapping("/customer/login")
    public String loginCustomer(@RequestParam String email,
                                @RequestParam String password,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Optional<Customer> customerOpt = customerRepository.findByEmail(email);

        if (customerOpt.isPresent()) {
            Customer customer = customerOpt.get();
            if (customer.getPassword().equals(password)) {
                session.setAttribute("loggedInCustomer", customer);
                session.setAttribute("userId", customer.getId());
                session.setAttribute("userRole", "customer");
                return "redirect:/customer/dashboard";
            }
        }

        redirectAttributes.addFlashAttribute("error", "Invalid email or password for customer account.");
        return "redirect:/login";
    }

    @GetMapping("/services")
    public String viewServicesAndProviders(Model model) {
        List<Provider> providers = providerService.getAllProviders();
        model.addAttribute("providers", providers);
        return "provider/services"; 
    }

    @GetMapping("/providers/{id}")
public String viewProviderProfile(@PathVariable Long id, HttpSession session, Model model) {
    Provider provider = providerService.getProviderById(id);
    List<Review> reviews = reviewRepository.findByProviderIdWithReplies(id);

    Provider loggedInProvider = (Provider) session.getAttribute("loggedInProvider");
    boolean isOwner = loggedInProvider != null
            && provider.getId() != null
            && loggedInProvider.getId().equals(provider.getId());

    model.addAttribute("provider", provider);
    model.addAttribute("reviews", reviews);
    model.addAttribute("loggedInProvider", loggedInProvider);
    model.addAttribute("isOwner", isOwner);
    return "provider/provider";
}

@GetMapping("/about")
public String aboutPage() {
    return "about";
}

@GetMapping("/help")
public String helpPage() {
    return "help";
}

}