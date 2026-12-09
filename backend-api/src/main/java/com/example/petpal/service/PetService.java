package com.example.petpal.service;

import com.example.petpal.entity.*;
import com.example.petpal.repository.*;
import com.example.petpal.dto.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Optional;

@Service
@Transactional
public class PetService {
    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;
    private final ServiceBookingRepository bookingRepository;

    public PetService(PetRepository petRepository,
        CustomerRepository customerRepository,
        ServiceBookingRepository bookingRepository
    ) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
        this.bookingRepository = bookingRepository;
    }

    public PetResponse register(Customer customer, PetRegistrationRequest request) {
        Pet pet = new Pet();
        pet.setCustomer(customer);
        pet.setName(request.name().trim());
        pet.setBreed(request.breed().trim());
        pet.setAge(request.age());
        pet.setWeight(request.weight());
        return PetResponse.from(petRepository.save(pet));
    }

    @Transactional(readOnly = true)
    public PetResponse getProfile(Long petId) {
        return PetResponse.from(findPet(petId));
    }

    public PetResponse updateProfile(Long petId, PetUpdateRequest request) {
        Pet pet = findPet(petId);
        pet.setName(request.name().trim());
        pet.setBreed(request.breed().trim());
        pet.setAge(request.age());
        pet.setWeight(request.weight());
        return PetResponse.from(petRepository.save(pet));
    }

    public Pet findPet(Long petId) {
        return petRepository.findById(petId)
                .orElseThrow(() -> new NotFoundException("Pet " + petId + " was not found."));
    }

    private Pet findOwnedPet(Long customerId, Long petId) {
        Pet pet = findPet(petId);
        if (!pet.getCustomer().getId().equals(customerId)) {
            throw new NotFoundException("Pet " + petId + " was not found.");
        }
        return pet;
    }


     @Transactional(readOnly = true)
    public PetResponse getOwnedProfile(Long customerId, Long petId) {
        return PetResponse.from(findOwnedPet(customerId, petId));
    }

    public PetResponse updateOwnedProfile(Long customerId, Long petId, PetUpdateRequest request) {
        Pet pet = findOwnedPet(customerId, petId);
        pet.setName(request.name().trim());
        pet.setBreed(request.breed().trim());
        pet.setAge(request.age());
        pet.setWeight(request.weight());
        return PetResponse.from(petRepository.save(pet));
    }
        public void delete(Long customerId, Long petId) {
        Pet pet = findPet(petId);
        // check if the customer owns the pet
        if (!pet.getCustomer().getId().equals(customerId)) {
            throw new NotFoundException("Pet " + petId + " was not found.");
        }
        // check for current bookings
        if (bookingRepository.existsByPetId(petId)) {
            throw new ConflictException("This pet has bookings - cancel bookings first!");
        }
        petRepository.delete(pet);
    }

}