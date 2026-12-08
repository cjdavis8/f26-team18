package com.example.petpal.controller;

<<<<<<< Updated upstream
import com.example.petpal.model.Provider;
import com.example.petpal.model.Review;
import com.example.petpal.repository.CustomerRepository;
import com.example.petpal.repository.ProviderRepository;
import com.example.petpal.repository.ReviewRepository;
import com.example.petpal.service.ProviderService;

import jakarta.servlet.http.HttpSession; // Use javax.servlet.http.HttpSession if on Spring Boot 2.x
=======
import java.util.List;
import java.util.Optional;
>>>>>>> Stashed changes

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

<<<<<<< Updated upstream
import java.util.Optional;
import java.util.List;
=======
import com.example.petpal.dto.BookingServiceResponse;
import com.example.petpal.dto.CustomerRegistrationRequest;
import com.example.petpal.dto.CustomerResponse;
import com.example.petpal.entity.Customer;
import com.example.petpal.model.Provider;
import com.example.petpal.model.Review;
import com.example.petpal.repository.CustomerRepository;
import com.example.petpal.repository.ProviderRepository;
import com.example.petpal.repository.ReviewRepository;
import com.example.petpal.service.BookingService;
import com.example.petpal.service.CustomerService;
import com.example.petpal.service.ProviderService;

import jakarta.servlet.http.HttpSession; // Use javax.servlet.http.HttpSession if on Spring Boot 2.x
import jakarta.validation.Valid;
>>>>>>> Stashed changes

@Controller
public class HomeController {

    @Autowired
    private ProviderRepository ProviderRepository;

    @Autowired
    private ProviderService providerService;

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

<<<<<<< Updated upstream
=======
    @PostMapping("/customer/register")
    public String createCustomer(@Valid CustomerRegistrationRequest request, HttpSession session) {
        CustomerResponse customer = customerService.register(request);
        session.setAttribute("userId", customer.id());
        session.setAttribute("userRole", "customer");
        session.setAttribute("loggedInCustomer", customer);
        return "redirect:/customer/dashboard";
    }

>>>>>>> Stashed changes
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
    model.addAttribute("isLoggedIn", true); // <--- Add this flag
    return "provider/dashboard";
}

@PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Clears all session attributes (including loggedInProvider)
        return "redirect:/";
    }

    // --- Database-Backed Authentication Endpoints ---

    @PostMapping("/provider/login")
public String loginProvider(@RequestParam String email, 
                            @RequestParam String password, 
                            HttpSession session,
                            RedirectAttributes redirectAttributes) { // Switch Model to RedirectAttributes
    Optional<Provider> providerOpt = ProviderRepository.findByEmail(email);

    if (providerOpt.isPresent()) {
        Provider provider = providerOpt.get();
        if (provider.getPassword().equals(password)) {
            // Save provider in session upon successful login
            session.setAttribute("loggedInProvider", provider);
            return "redirect:/provider/dashboard";
        }
    }

    // If login fails, redirect back to /login with an error flag
    redirectAttributes.addFlashAttribute("error", "Invalid email or password for service provider account.");
    return "redirect:/login";
}

    // Inject ProviderService via constructor
    public HomeController(ProviderService providerService) {
        this.providerService = providerService;
    }

    // Existing login/homepage mappings...

    @GetMapping("/services")
    public String viewServicesAndProviders(Model model) {
        List<Provider> providers = providerService.getAllProviders();
        model.addAttribute("providers", providers);
        return "provider/services"; // Matches templates/provider/services.ftlh
    }

    @Autowired
    private ReviewRepository reviewRepository;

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

    @GetMapping("/customer/browse-providers")
    public String browseProviders(Model model) {
        model.addAttribute("providers", providerService.getAllProviders());
        return "customer/browse-providers";
}

@Autowired
private BookingService bookingService;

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

}
