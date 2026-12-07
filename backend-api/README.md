
# StudioShare Backend API

## Project Overview

StudioShare is a web application that allows providers to list creative spaces and manage bookings.

The backend is developed using Spring Boot, Java, Spring Data JPA, and Neon PostgreSQL.

The application uses the Model-View-Controller (MVC) architecture to separate application data, user interfaces, and request handling.

## MVC Architecture

### Model

The Model represents application data and database interactions.

- `Provider.java` - Represents a space provider.
- `Service.java` - Represents a creative space listing.
- `Booking.java` - Represents a booking for a creative space.
- `ProviderRepository.java` - Accesses provider records.
- `ServiceRepository.java` - Accesses studio listings.
- `BookingRepository.java` - Accesses booking records.

### View

FreeMarker templates provide the Provider user interface.

- `provider-dashboard.ftlh` - Provider dashboard.
- `provider-listings.ftlh` - Displays studio listings.
- `create-listing.ftlh` - Form for creating listings.
- `edit-listing.ftlh` - Form for editing listings.
- `listing-not-found.ftlh` - Displays an error when a listing cannot be found.
- `provider-bookings.ftlh` - Displays bookings and allows status updates.

### Controller

Controllers handle requests from the user interface and API clients.

- `ProviderPageController.java` - Handles Provider webpage requests.
- `ProviderController.java` - Handles Provider API requests.
- `ServiceController.java` - Handles studio listing API requests.
- `BookingController.java` - Handles booking API requests.

### Service Layer

Service classes contain application logic and communicate with repositories.

- `ProviderService.java` - Provider operations.
- `StudioListingService.java` - Listing creation and modification.
- `BookingService.java` - Booking retrieval, creation, and status updates.

---

## Provider Use Cases and MVC Mapping

### US-1: Create Studio Listing

**Purpose:** Allow providers to create creative space listings.

**Model:**
- `Service.java`
- `Provider.java`
- `ServiceRepository.java`
- `ProviderRepository.java`

**View:**
- `create-listing.ftlh`
- `provider-dashboard.ftlh`

**Controller:**
- `ProviderPageController.java`

**Service:**
- `StudioListingService.java`

**Implementation:**

1. The provider opens the Create Listing webpage.
2. The provider enters listing information.
3. `ProviderPageController` validates the submitted fields.
4. `StudioListingService` creates the listing.
5. The repository saves the listing in Neon PostgreSQL.

### US-2: Edit Studio Listing

**Purpose:** Allow providers to modify existing creative space listings.

**Model:**
- `Service.java`
- `ServiceRepository.java`

**View:**
- `provider-listings.ftlh`
- `edit-listing.ftlh`
- `listing-not-found.ftlh`

**Controller:**
- `ProviderPageController.java`

**Service:**
- `StudioListingService.java`

**Implementation:**

1. The provider opens the My Listings webpage.
2. The provider selects an existing listing.
3. The application displays the Edit Listing form.
4. The provider updates listing information.
5. `ProviderPageController` validates the changes.
6. `StudioListingService` saves the updated listing.
7. The changes are stored in Neon PostgreSQL.

### US-3: Manage Bookings

**Purpose:** Allow providers to view and manage bookings for creative spaces.

**Model:**
- `Booking.java`
- `BookingRepository.java`
- `Provider.java`
- `Service.java`

**View:**
- `provider-dashboard.ftlh`
- `provider-bookings.ftlh`

**Controller:**
- `ProviderPageController.java`
- `BookingController.java`

**Service:**
- `BookingService.java`

**Implementation:**

1. The provider opens Manage Bookings from the dashboard.
2. The provider enters a Provider ID to retrieve bookings.
3. The application displays booking details and statuses.
4. The provider selects Confirm Booking or Cancel Booking.
5. The controller processes the status update.
6. `BookingService` updates the booking status.
7. `BookingRepository` saves the change in Neon PostgreSQL.

---

## Booking API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/bookings` | Retrieve bookings, optionally filtered by provider or service |
| GET | `/api/bookings/{id}` | Retrieve a booking by ID |
| POST | `/api/bookings` | Create a booking |
| PUT | `/api/bookings/{id}/status` | Update a booking's status |
| DELETE | `/api/bookings/{id}` | Cancel a booking |

## Testing

The booking API was tested using Bruno.

Provider functionality was tested through the StudioShare webpages and verified using Neon PostgreSQL.

### Verified Booking Tests

- Retrieved bookings associated with Provider ID 1.
- Created Booking #3 with status PENDING.
- Updated Booking #3 to CONFIRMED.
- Verified Booking #3's status in Neon PostgreSQL.
- Created Booking #4 with status PENDING.
- Updated Booking #4 to CANCELLED.
- Verified Booking #4's status in Neon PostgreSQL.

## Database

StudioShare uses Neon PostgreSQL for persistent data storage.

Main database tables include:

- `providers`
- `services`
- `bookings`
- `customers`

The backend communicates with the database through Spring Data JPA repositories.

## Note on Access Control

The current Provider booking page uses a manually entered Provider ID to retrieve bookings.

Authentication and provider-specific authorization must be verified separately against the SRS security requirements before the system can be considered fully compliant.

## Customer Implementation

Customer use-case MVC mappings are maintained by the team member responsible for the Customer functionality and should be added after final integration verification.
