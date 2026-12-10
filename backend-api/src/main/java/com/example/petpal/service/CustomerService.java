package com.example.petpal.service;

import com.example.petpal.entity.Customer;
import com.example.petpal.entity.Pet;
import com.example.petpal.repository.CustomerRepository;
import com.example.petpal.repository.PetRepository;
import com.example.petpal.dto.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.List;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse register(CustomerRegistrationRequest request) {
        return registerWithPets(request, List.of());
    }

    public CustomerResponse registerWithPets(CustomerRegistrationRequest request, List<PetDetails> pets) {
        ensureEmailAvailable(request.email());
        validatePasswordLength(request.password());
        validatePets(pets);
        Customer customer = new Customer();
        customer.setName(request.name().trim());
        customer.setEmail(request.email().trim().toLowerCase(Locale.ROOT));
        customer.setPassword(request.password());
        for (PetDetails details : pets) {
            Pet pet = new Pet();
            pet.setCustomer(customer);
            pet.setName(details.name().trim());
            pet.setBreed(details.breed().trim());
            pet.setAge(details.age());
            pet.setWeight(details.weight());
            customer.AddPet(pet);
        }
        return CustomerResponse.from(customerRepository.save(customer));
    }

    private void validatePets(List<PetDetails> pets) {
        for (int i = 0; i < pets.size(); i++) {
            PetDetails p = pets.get(i);
            String who = "Pet " + (i + 1) + ": ";
            if (p.name() == null || p.name().isBlank() || p.name().length() > 100) {
                throw new BadRequestException(who + "name is required (max 100 characters).");
            }
            if (p.breed() == null || p.breed().isBlank() || p.breed().length() > 100) {
                throw new BadRequestException(who + "breed is required (max 100 characters).");
            }
            if (p.age() < 0 || p.age() > 100) {
                throw new BadRequestException(who + "age must be between 0 and 100.");
            }
            if (p.weight() < 1 || p.weight() > 2000) {
                throw new BadRequestException(who + "weight must be between 1 and 2000.");
            }
        }
    }


    @Transactional(readOnly = true)
    public CustomerResponse getProfile(Long customerId) {
        return CustomerResponse.from(findCustomer(customerId));
    }

    public CustomerResponse updateProfile(Long customerId, CustomerUpdateRequest request) {
        Customer customer = findCustomer(customerId);
        if (!customer.getEmail().equalsIgnoreCase(request.email())
                && customerRepository.existsByEmailIgnoreCase(request.email())) {
            throw new ConflictException("An account with that email already exists.");
        }
        customer.setName(request.name().trim());
        customer.setEmail(request.email().trim().toLowerCase(Locale.ROOT));
        return CustomerResponse.from(customerRepository.save(customer));
    }


    public Customer findCustomer(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer " + customerId + " was not found."));
    }

    private void ensureEmailAvailable(String email) {
        if (customerRepository.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("An account with that email already exists.");
        }
    }

    private void validatePasswordLength(String password) {
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadRequestException("Password must be no more than 72 UTF-8 bytes.");
        }
    }

}