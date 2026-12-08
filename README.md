# Studio Share

## Team Members

- Caleb James
- Clay Hyka

## Project Description

Studio Share is a platform for small groups that need short-term access to specialized creative spaces.

The application makes renting these spaces easier by allowing users to find and book available spaces in one place.

The goal is to make creative spaces quicker and easier to discover while helping space owners reach potential renters.

## Project Implementation

StudioShare is implemented using Java, Spring Boot, FreeMarker, Spring Data JPA, and Neon PostgreSQL.

The application follows the Model-View-Controller (MVC) architecture.

- **Model:** Represents application data, including providers, customers, studio listings, and bookings.
- **View:** FreeMarker templates display the Provider webpages.
- **Controller:** Spring Boot controllers process webpage and API requests.
- **Service Layer:** Contains application logic for creating, updating, and retrieving information.
- **Repository Layer:** Uses Spring Data JPA to communicate with the Neon PostgreSQL database.

The backend provides REST API endpoints that can be tested using Bruno.

StudioShare stores application information in PostgreSQL so that listings and bookings can be saved and retrieved.

## App Functions

### 1. Customer/Renter

1. **Create/modify customer profile** — Users can create and manage their accounts.
2. **View available spaces** — Users can browse available creative spaces.
3. **Book available time slots** — Users can check availability and reserve time slots.
4. **View/manage bookings** — Users can view and manage their reservations.
5. **Write reviews for bookings** — Users can create reviews for listings or bookings they choose.

Customer functionality is maintained by the team member responsible for the Customer implementation. Its final implementation status must be verified before submission.

### 2. Provider/Space Owner

1. **Create/modify provider profile** — Providers can create and update their account information.
2. **Create studio listings** — Providers can add creative spaces with a title, description, location, hourly price, capacity, and image URL.
3. **Edit studio listings** — Providers can update information for existing creative spaces.
4. **Manage availability** — Providers can set when their creative spaces are available.
5. **View bookings** — Providers can retrieve bookings associated with their Provider ID.
6. **Confirm bookings** — Providers can update pending bookings to CONFIRMED.
7. **Cancel bookings** — Providers can update bookings to CANCELLED.

The Provider listing and booking-management workflows have been implemented using Spring Boot, FreeMarker, and Neon PostgreSQL.

Booking confirmation and cancellation were tested through the Provider webpage, with the final statuses verified in Neon PostgreSQL.

Provider profile management and availability functionality should be verified against the final code before being marked complete.

### 3. SysAdmin

1. **Manage users** — Administrators can manage customer and provider accounts.
2. **Moderate listings** — Administrators can review and remove inappropriate listings.
3. **Monitor platform activity** — Administrators can monitor activity on the platform.
4. **Remove inappropriate content** — Administrators can remove content that violates platform rules.

SysAdmin functionality is included in the original project requirements. Its implementation status must be verified before the final submission.

## Project Folder Organization

The StudioShare repository is organized into separate folders for backend implementation, project documentation, high-fidelity prototypes, and API-related work.

```text
f26-Team14/
│
├── backend-api/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   │       ├── static/
│   │   │       ├── templates/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   ├── mvnw
│   ├── mvnw.cmd
│   ├── Dockerfile
│   └── README.md
│
├── docs/
│   ├── README.md
│   ├── StudioShareSRS.md
│   ├── StudioShareTestingPlan.md
│   └── StudioShare.pptx
│
├── high-fidelity-prototype/
│   ├── customer/
│   ├── provider/
│   ├── images/
│   └── README.md
│
├── Marvel-Character-API/
│
├── .gitignore
└── README.md
```

### Backend API Folder

The `backend-api` folder contains the Spring Boot application.

- `src/main/java` contains Java models, controllers, services, and repositories.
- `src/main/resources/templates` contains the FreeMarker webpages.
- `src/main/resources/static` contains resources used by the application.
- `src/main/resources/application.properties` contains application configuration.
- `src/test` contains application tests.
- `pom.xml` contains Maven project configuration.
- `README.md` documents the backend implementation and MVC mappings.

### Documentation Folder

The `docs` folder contains the project's documentation.

- `StudioShareSRS.md` — Software Requirements Specification and use cases.
- `StudioShareTestingPlan.md` — Testing scenarios for the project's functional and non-functional requirements.
- `StudioShare.pptx` — Project presentation.
- `README.md` — Additional project documentation.

### High-Fidelity Prototype Folder

The `high-fidelity-prototype` folder contains the original interface prototypes.

- `customer` — Customer interface prototype.
- `provider` — Provider interface prototype.
- `images` — Images used by the prototypes.
- `README.md` — Prototype documentation.

### Marvel-Character-API Folder

The repository also contains a `Marvel-Character-API` folder, separate from the StudioShare backend implementation.

## Provider Use Cases

The Provider implementation addresses three user stories from the StudioShare SRS.

| Use Case | Description | Implementation |
|---|---|---|
| US-1 | Create Studio Listing | Provider listing form, controller, service, and repository |
| US-2 | Edit Studio Listing | Provider editing form, controller, service, and repository |
| US-3 | Manage Bookings | Provider booking webpage, controller, service, and repository |

Additional implementation details are documented in `backend-api/README.md`.

## Testing

StudioShare uses Bruno to test backend REST API endpoints.

The Provider webpages were tested through the locally running Spring Boot application.

Neon PostgreSQL was used to verify that application data was saved and retrieved successfully.

### Verified Provider Booking Tests

| Test | Result |
|---|---|
| Retrieve bookings for Provider ID 1 | PASSED |
| Create Booking #3 | PASSED |
| Confirm Booking #3 | PASSED |
| Verify Booking #3 status in PostgreSQL | PASSED |
| Create Booking #4 | PASSED |
| Cancel Booking #4 | PASSED |
| Verify Booking #4 status in PostgreSQL | PASSED |

Booking #3 was successfully updated to CONFIRMED.

Booking #4 was successfully updated to CANCELLED.

The full testing scenarios are documented in `docs/StudioShareTestingPlan.md`.

## Final Project Documentation

The following documents describe the final StudioShare project:

- `docs/StudioShareSRS.md` — Requirements and user stories.
- `docs/StudioShareTestingPlan.md` — Functional and non-functional testing scenarios.
- `backend-api/README.md` — MVC implementation and use-case mappings.
- Main `README.md` — Project overview and folder organization.

The UML class diagram and Customer implementation documentation must be verified as part of the final project review.

## Project Status

The main Provider listing and booking-management functionality has been implemented and tested.

The final project review will verify the remaining requirements, integration between Customer and Provider functionality, access control, and documentation accuracy.

The project will be demonstrated during the CSC 340 final presentation.