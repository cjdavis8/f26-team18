package com.example.petpal.service;

import com.example.petpal.dto.*;
import com.example.petpal.entity.*;
import com.example.petpal.model.*;

import com.example.petpal.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
@Transactional
public class BookingService {
    private final ServiceBookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final ServiceRepository serviceRepository;
    private final TimeslotRepository timeslotRepository;
    private final PetRepository petRepository;

    public BookingService(
            ServiceBookingRepository bookingRepository,
            CustomerRepository customerRepository,
            ServiceRepository serviceRepository,
            TimeslotRepository timeslotRepository,
            PetRepository petRepository) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.serviceRepository = serviceRepository;
        this.timeslotRepository = timeslotRepository;
        this.petRepository = petRepository;
    }

    public BookingServiceResponse book(Long customerId, Long petId, BookingRequest request) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer " + customerId + " was not found."));
        Pet pet = petRepository.findById(petId).orElseThrow(()-> new NotFoundException("Pet " + petId + " was not found."));
        ServiceEntity serviceEntity = serviceRepository.findById(request.serviceEntityId())
                .orElseThrow(() -> new NotFoundException(
                        "Service " + request.serviceEntityId() + " was not found."));


        // Customers may only book for their own pets.
        if (!pet.getCustomer().getId().equals(customerId)) {
            throw new NotFoundException("Pet " + petId + " was not found.");
        }

        Timeslot timeslot = lockTimeslot(request.timeslotId());
        ensureBookable(timeslot);
        if (serviceEntity.getProvider() == null
                || !serviceEntity.getProvider().getId().equals(timeslot.getProvider().getId())) {
            throw new BadRequestException("The selected service and timeslot belong to different providers.");
        }

        ServiceBooking booking = new ServiceBooking();
        booking.setPet(pet);
        booking.setCustomer(customer);
        booking.setServiceEntity(serviceEntity);
        booking.setStatus("BOOKED");
        booking.setTimeslot(timeslot);
        timeslot.setIsAvailable(false);
        return BookingServiceResponse.from(bookingRepository.save(booking));
    }

    @Transactional(readOnly = true)
    public List<TimeslotResponse> listAvailableTimeslots(Long providerId) {
        return timeslotRepository.findAvailableForProvider(providerId, LocalDateTime.now())
                .stream().map(TimeslotResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<BookingServiceResponse> listForCustomer(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new NotFoundException("Customer " + customerId + " was not found.");
        }
        return bookingRepository.findAllByCustomerIdOrderByIdDesc(customerId)
                .stream().map(BookingServiceResponse::from).toList();
    }

    /** Bookings whose end time is before now (finished sessions). Cancelled and unscheduled bookings are skipped. */
    @Transactional(readOnly = true)
    public List<BookingServiceResponse> listPastForCustomer(Long customerId) {
        LocalDateTime now = LocalDateTime.now();
        return listForCustomer(customerId).stream()
                .filter(b -> !"CANCELLED".equalsIgnoreCase(b.status()))
                .filter(b -> b.endTime() != null && b.endTime().isBefore(now))
                .toList();
    }

    /** Bookings whose end time is after now (not yet finished). Cancelled and unscheduled bookings are skipped. */
    @Transactional(readOnly = true)
    public List<BookingServiceResponse> listUpcomingForCustomer(Long customerId) {
        LocalDateTime now = LocalDateTime.now();
        return listForCustomer(customerId).stream()
                .filter(b -> !"CANCELLED".equalsIgnoreCase(b.status()))
                .filter(b -> b.endTime() != null && b.endTime().isAfter(now))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<BookingServiceResponse> listForProvider(Long providerId) {
        return bookingRepository.findAllByServiceEntity_Provider_IdOrderByIdDesc(providerId)
                .stream().map(BookingServiceResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public BookingServiceResponse getForCustomer(Long customerId, Long bookingId) {
        ServiceBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Service booking " + bookingId + " was not found."));
        ensureCustomerOwns(booking, customerId);
        return BookingServiceResponse.from(booking);
    }

    public BookingServiceResponse cancel(Long customerId, Long bookingId) {
        ServiceBooking booking = lockbooking(bookingId);
        ensureCustomerOwns(booking, customerId);
        ensureBooked(booking);
        booking.setStatus("CANCELLED");
        // Bookings made without a timeslot have nothing to release.
        if (booking.getTimeslot() != null) {
            Timeslot timeslot = lockTimeslot(booking.getTimeslot().getId());
            timeslot.setIsAvailable(true);
            booking.setTimeslot(null);
        }
        return BookingServiceResponse.from(bookingRepository.save(booking));
    }

    public BookingServiceResponse reschedule(
            Long customerId, Long bookingId, RescheduleBookingRequest request) {
        ServiceBooking booking = lockbooking(bookingId);
        ensureCustomerOwns(booking, customerId);
        ensureBooked(booking);
        return BookingServiceResponse.from(bookingRepository.save(booking));
    }

    public BookingServiceResponse markCompleted(Long trainerId, Long bookingId) {
        ServiceBooking booking = lockbooking(bookingId);
        if (!booking.getServiceEntity().getProvider().getId().equals(trainerId)) {
            throw new NotFoundException("Training booking " + bookingId + " was not found for trainer "
                    + trainerId + ".");
        }
        ensureBooked(booking);
        booking.setStatus("COMPLETED");
        return BookingServiceResponse.from(bookingRepository.save(booking));
    }

    public BookingServiceResponse updateNotes(
            Long customerId, Long bookingId) {
        ServiceBooking booking = lockbooking(bookingId);
        ensureCustomerOwns(booking, customerId);
        if ("CANCELLED".equalsIgnoreCase(booking.getStatus())) {
            throw new ConflictException("Notes cannot be updated for a cancelled booking.");
        }
        return BookingServiceResponse.from(bookingRepository.save(booking));
    }

    private void ensureBookable(Timeslot timeslot) {
        if (!Boolean.TRUE.equals(timeslot.getIsAvailable())) {
            throw new ConflictException("The selected timeslot is no longer available.");
        }
        if (timeslot.getServiceBooking() != null) {
            throw new ConflictException("The selected timeslot already has a booked booking.");
        }
        if (!timeslot.getStartTime().isAfter(LocalDateTime.now())) {
            throw new ConflictException("The selected timeslot is in the past.");
        }
    }

    private void ensureBooked(ServiceBooking booking) {
        if (!"BOOKED".equals(booking.getStatus().toUpperCase(Locale.ROOT))) {
            throw new ConflictException("Only booked bookings can be changed.");
        }
    }

    private void ensureCustomerOwns(ServiceBooking booking, Long customerId) {
        if (!booking.getCustomer().getId().equals(customerId)) {
            throw new NotFoundException("Service booking " + booking.getId() + " was not found for customer "
                    + customerId + ".");
        }
    }

    private Timeslot lockTimeslot(Long timeslotId) {
        return timeslotRepository.findByIdForUpdate(timeslotId)
                .orElseThrow(() -> new NotFoundException("Timeslot " + timeslotId + " was not found."));
    }

    private ServiceBooking lockbooking(Long bookingId) {
        return bookingRepository.findByIdForUpdate(bookingId)
                .orElseThrow(() -> new NotFoundException(
                        "Service booking " + bookingId + " was not found."));
    }
}