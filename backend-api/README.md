# PetPal backend API

Set the local environment variables in application.properties or in terminal beforehand.

# UML

![Class Diagram](../docs/project-backendapio_uml.png)

# Customer Endpoints
| Method | Path                            | Purpose                                                    | Response code | Error codes | User story                                                              |
| ------ | ------------------------------- | ---------------------------------------------------------- | ------------- | ----------- | ----------------------------------------------------------------------- |
| `POST` | `/api/customers`                | Register a new customer.  | `201 Created` | `400, 409`  |  New customer Creation
| `PUT` | `/api/customers/{id}`                | update existing customer details.  | `201 Created` | `400, 409`  |  update customer profile
| `GET` | `/api/services`                | Browse provider services.  | `201 Created` | `400, 409`  |  Browse Services
| `POST` | `/api/customers/{id}/subscriptions`                | Subscribe to a service.  | `200 OK` | `400, 409`  |  Subscribe to Service
| `POST` | `/api/services/{serviceId}/reviews`                | Add a review to a service.  | `201 Created` | `400, 409`  |  review a service

# Provider Endpoints
| Method | Path                            | Purpose                                                    | Response code | Error codes | User story                                                              |
| ------ | ------------------------------- | ---------------------------------------------------------- | ------------- | ----------- | ----------------------------------------------------------------------- |
| `GET` | `/api/providers`                | Retrieve a list of all service providers.  | `200 OK` | `400, 409`  |  View Services
| `GET` | `/api/providers/{id}`                | Retrieve details and services of a specific provider  | `200 OK` | `400, 409`  |  View Details
| `POST` | `/api/providers`                | Register a new service provider.  | `201 Created` | `400, 409`  |  New Provider Creation
| `PUT` | `/api/providers/{id}`                | Update existing provider details.  | `200 OK` | `400, 409`  |  Update Provider Profile
| `DELETE` | `/api/providers/{id}`                | Remove a provider and their associated services  | `204 No Content` | `400, 409`  | Delete Profile
| `GET` | `/api/provider/appointments`                | View appointments  | `201 Created` | `400, 409`  |  View appointments
| `POST` | `/api/services`                | Add a new service offering to a provider.  | `201 Created` | `400, 409`  |  Add Service
| `POST` | `/provider/appointments/{bookingId}/complete`                | Booking completed.  | `200 OK` | `400, 409`  |  Complete booking
| `PUT` | `/api/services/{id}`                | Update an existing service's details or price.  | `200 OK` | `400, 409`  |  Update Service
| `POST` | `/api/reviews/{reviewId}/replies`                | Add a reply to a specific review.  | `201 Created` | `400, 409`  |  Reply to reviews



## Example Request

### 1. Create Provider (`POST /api/providers`)
```json
{
  "name": "Paws & Bubbles Pet Spa",
  "email": "hello@pawsandbubbles.com",
  "category": "Pet Grooming"
}
```
### 2. Update Provider (PUT /api/providers/{id})
``` json
{
  "name": "Paws & Bubbles Grooming & Boarding",
  "email": "care@pawsandbubbles.com",
  "category": "Pet Grooming & Boarding"
}
```
### 3. Create Service (POST /api/services)
``` JSON
{
  "title": "Full-Service Dog Grooming & De-Shedding",
  "description": "Includes warm oatmeal bath, blow-dry, breed-specific trim, nail clipping, and ear cleaning.",
  "price": 75.00,
  "provider": {
    "id": 1
  }
}
```

### 4. Update Service (PUT /api/services/{id})
``` JSON
{
  "title": "Deluxe Dog Grooming & Teeth Brushing",
  "description": "Full bath, trim, nail grinding, ear cleaning, and enzymatic breath-freshening brush.",
  "price": 90.00
}
```

### 5. Create Review Reply (POST /api/reviews/{reviewId}/replies)
``` JSON
{
  "replyText": "Thank you so much! Bella was an absolute sweetheart during her groom and we look forward to seeing her next month."
}
```

### 6. Create Available Timeslot
``` JSON
{
  "startTime": "2026-12-10T10:00:00",
  "endTime": "2026-12-10T11:30:00",
  "isAvailable": true,
  "provider": {
    "id": 1
  }
}
```

### 7. Book an Appointment (POST /api/bookings — BookingRequest)
``` JSON
{
  "customerId": 1,
  "petId": 1,
  "serviceEntityId": 1,
  "timeslotId": 1
}
``` 
