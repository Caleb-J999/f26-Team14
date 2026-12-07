
# StudioShare UML Class Diagram

**Project:** StudioShare
**Course:** CSC 340
**Date:** 2026-12-06

## Provider, Listing, and Booking Classes

```mermaid
classDiagram
    class Provider {
        -Long providerId
    }

    class Service {
        -Long serviceId
        -String title
        -String description
        -String location
        -BigDecimal pricePerHour
        -Integer capacity
        -String imageUrl
        -Boolean isActive
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
    }

    class Booking {
        -Long bookingId
        -Long customerId
        -LocalDateTime startTime
        -LocalDateTime endTime
        -String status
        -BigDecimal totalPrice
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
    }

    class ProviderPageController {
        +showProviderDashboard()
        +showProviderListings(Model)
        +showCreateListingPage()
        +createListing(...)
        +showEditListingPage(Long, Model)
        +updateListing(...)
    }

    class BookingController {
        +getAllBookings(Long, Long)
        +getBookingById(Long)
        +createBooking(Booking)
        +updateBookingStatus(Long, String)
        +cancelBooking(Long)
    }

    class StudioListingService {
        +getAllServices()
        +getServiceById(Long)
        +createService(Long, Service)
        +updateService(Long, Service)
        +deleteService(Long)
    }

    class BookingService {
        +getAllBookings()
        +getBookingById(Long)
        +getBookingsByProvider(Long)
        +getBookingsByService(Long)
        +createBooking(Booking)
        +updateBookingStatus(Long, String)
        +cancelBooking(Long)
    }

    class ProviderRepository {
        <<Repository>>
    }

    class ServiceRepository {
        <<Repository>>
    }

    class BookingRepository {
        <<Repository>>
    }

    Provider "1" --> "0..*" Service : lists
    Provider "1" --> "0..*" Booking : receives
    Service "1" --> "0..*" Booking : booked for

    ProviderPageController --> StudioListingService
    StudioListingService --> ServiceRepository
    StudioListingService --> ProviderRepository

    BookingController --> BookingService
    BookingService --> BookingRepository

    ServiceRepository --> Service
    ProviderRepository --> Provider
    BookingRepository --> Booking
```

## Implementation Notes

- `Provider` represents a space owner.
- `Service` represents a creative studio listing.
- `Booking` represents a reservation.
- Controllers receive requests from the application or Bruno.
- Services handle application logic.
- Repositories manage database operations through Spring Data JPA.
- Neon PostgreSQL stores the application records.
