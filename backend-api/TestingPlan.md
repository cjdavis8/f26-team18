    Christopher Davis
    Shaun Sampson

**Project Name:** PetPal
**Version:** 1.0
**Date:** 12/8/26
**Purpose:** An application for Pet Grooming and other services.

## Actors

- Provider P: Pet Care Provider (Groomer, Sitter, Walker, or Boarding Specialist)
- Customer C: Pet Owner seeking pet care services for their pets
- Service S: Pet Care Service offered by a Provider

## Use Cases

#### 1. Provider: US-5 — Create and update provider profile, US-6 — Define services and pricing

1. Provider P1 logs in and creates a profile with credentials and certifications.
2. P1 updates their profile to add pet care specialties (e.g., grooming, boarding, dog walking) and available timeslots.
3. P1 creates a new service S1 with searchable criteria (title, category, description, price).
4. P1 logs out.

#### 2. Customer: US-1 — Register & manage profile and pets

1. Customer C1 logs in for the first time and creates a profile.
2. C1 edits their profile to add pet details (species, breed, care preferences).
3. C1 exits.

#### 3. Customer: US-3 — Book a pet care appointment, US-4 — Write a review after a service

1. Customer C2 logs in for the first time and creates a profile with their pet.
2. C2 edits their profile to add pet care preferences.
3. Customer C2 selects a recommended provider and books an appointment for service S1 with provider P1 for their pet at a specific timeslot.
4. Customer C2's pet completes the scheduled care session with the provider.
5. C2 writes a review R1 for the completed booking and submits it.
6. The review R1 is saved and visible to other pet owners.

#### 4. Customer: US-2 — Browse providers by care category

1. Customer C1 logs in and navigates to the browse/services page.
2. C1 enters search criteria (e.g., grooming, walking, boarding, or species supported).
3. C1 views the list of providers matching the criteria.
4. C1 selects a provider P1 to view their profile, service S1, and review R1.
5. C1 books an appointment with provider P1 for service S1 and their pet at an available timeslot.

#### 5. Provider: US-7 — Respond to reviews

1. Provider P1 logs in and navigates to their profile or reviews section.
2. P1 selects review R1 and posts a reply to it.

#### 6. Provider: US-8 — View booking statistics

1. Provider 1 logs in and navigates to the provider dashboard/statistics view.
2. 1 views data on repeat pet owners, appointment attendance/completions, and customer feedback.
3. 1 uses this to adjust their services, pricing, and timeslot availability.
4. 1 logs out.

## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

**Scenario P1: Discover/Services page response time**

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for `/services` or `/customer/browse-providers` page load with 5 active providers and 10+ pet care services.
  2. Repeat 10 times.
- **Expected Outcome:** 95% of requests ≤ 2 seconds.

**Scenario P2: Provider profile details load < 1.5 seconds**

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for loading `/providers/{id}` with 5 services and 10 reviews.
  2. Repeat 10 times.
- **Expected Outcome:** 95% of requests ≤ 1.5 seconds.

### Security & Privacy Requirements

**Scenario S1: Role-based access control for provider and customer data**

- **Setup:** Customer tries to access provider-only data and vice versa
- **Steps:**
  1. Customer logs in.
  2. Attempts to navigate to `/provider/dashboard` or `/provider/appointments` and access provider-only data.
  3. Observe the response.
- **Expected Outcome:**
  - Access is denied.
  - Customer is redirected to an error page or `/login`.
  - No sensitive provider or other customers' booking data is exposed to the customer.

**Scenario S2: Provider cannot edit or delete a customer's review**

- **Setup:** Provider logs in; a customer has written a critical review for a completed appointment.
- **Steps:**
  1. Provider logs in.
  2. Views the customer's review on their provider profile.
  3. Attempts to edit or delete the customer's review (via URL or API).
- **Expected Outcome:**
  - Access is denied (provider can only submit a reply, not modify or remove the customer's review).
  - Provider is redirected to an error page, login page, or receives a `403 Forbidden` / `405 Method Not Allowed` response.
  - No sensitive customer data is exposed to the provider.

### Usability Requirements

**Scenario U1: New customer completes registration and books an appointment within 5 minutes**

- **Setup:** New pet owner participates in hallway testing with a facilitator observing the process.
- **Steps:**
  1. New customer registers and logs in for the first time.
  2. Customer adds their pet and care preferences to their profile.
  3. Customer browses available pet care services and selects one.
  4. Customer books an available timeslot with a provider for their pet.
  5. Record the time taken from registration/login to booking confirmation.
- **Expected Outcome:**
  - Time to complete registration, add a pet, and book an appointment is ≤ 5 minutes.