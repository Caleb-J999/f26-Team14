# StudioShare Testing Plan

**Project Name:** StudioShare
**Version:** 1.0
**Date:** 2026-12-06
**Team:** Caleb James, Clay Hyka
**Course:** CSC 340
**Purpose:** Requirements testing plan for the StudioShare application.

---

## Actors

- **Provider P:** A space owner who creates and edits creative space listings and manages bookings.
- **Customer C:** A renter who searches for and books creative spaces.
- **Service S:** A creative space listing offered by a Provider.

---

## Use Cases

### 1. Provider: US-1 — Create Studio Listing

1. Provider P1 opens the StudioShare Provider Dashboard.
2. P1 selects Create Listing.
3. P1 enters the studio title, description, location, price per hour, capacity, and image URL.
4. P1 submits the listing information.
5. The application validates the entered information.
6. The new listing is saved in Neon PostgreSQL.
7. P1 views the created listing through the application's listing functionality.

**Expected Outcome:** The creative space listing is successfully created and stored in the database.

### 2. Provider: US-2 — Edit Studio Listing

1. Provider P1 opens the Provider Dashboard.
2. P1 selects My Listings.
3. P1 selects an existing studio listing.
4. P1 opens the Edit Listing page.
5. P1 changes the studio information, such as the title, description, price, or capacity.
6. P1 selects Save Changes.
7. The application updates the listing in Neon PostgreSQL.
8. P1 views the updated listing information.

**Expected Outcome:** The listing changes are successfully saved and displayed.

### 3. Provider: US-3 — View and Manage Bookings

1. Provider P1 opens the Provider Dashboard.
2. P1 selects Manage Bookings.
3. P1 enters Provider ID 1.
4. P1 selects View Bookings.
5. The application retrieves the bookings associated with Provider ID 1.
6. P1 views booking information, including the studio, customer ID, reservation dates, total price, and booking status.
7. P1 selects a pending booking.
8. P1 updates the booking status using the available booking-management options.

**Expected Outcome:** The provider can retrieve booking details and update booking statuses. Changes are saved in Neon PostgreSQL.

**Verified Test — Confirm Booking:**

1. Create Booking #3 through the Bruno booking API.
2. Verify the initial booking status is PENDING.
3. Open the Provider Manage Bookings webpage.
4. Select Confirm Booking for Booking #3.
5. Submit the status update.
6. Open the Neon PostgreSQL SQL Editor.
7. Retrieve Booking #3 and verify its status.

**Actual Result:** Booking #3 was successfully updated from PENDING to CONFIRMED.

**Test Status:** PASSED

**Verified Test — Cancel Booking:**

1. Create Booking #4 through the Bruno booking API.
2. Verify the initial booking status is PENDING.
3. Open the Provider Manage Bookings webpage.
4. Select Cancel Booking for Booking #4.
5. Submit the status update.
6. Open the Neon PostgreSQL SQL Editor.
7. Retrieve Booking #4 and verify its status.

**Actual Result:** Booking #4 was successfully updated from PENDING to CANCELLED.

**Test Status:** PASSED

### 4. Customer — Register and Manage Profile

**Responsible Team Member:** Customer implementation

1. [Add the Customer registration scenario based on the final implemented functionality.]
2. [Add the Customer profile-management steps.]
3. [Verify that the Customer information is saved and retrieved.]

**Expected Outcome:** Customer information is correctly saved and retrieved.

**Test Status:** Pending Customer implementation verification.

### 5. Customer — Browse Creative Spaces

**Responsible Team Member:** Customer implementation

1. [Add the steps for accessing available creative spaces.]
2. [Add the implemented search or browsing functionality.]
3. [Verify that the Customer can view available creative spaces.]

**Expected Outcome:** The Customer can view creative spaces available through StudioShare.

**Test Status:** Pending Customer implementation verification.

### 6. Customer — Book a Creative Space

**Responsible Team Member:** Customer implementation

1. [Add the implemented Customer booking workflow.]
2. [Identify how the Customer selects a creative space and reservation time.]
3. [Describe how the booking is submitted.]
4. [Verify that the reservation is saved in the database.]

**Expected Outcome:** The Customer can create a booking that is stored in Neon PostgreSQL.

**Test Status:** Pending Customer implementation verification.

---

## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

**Scenario P1: Creative Space Listings Load Within 3 Seconds**

- **Setup:** StudioShare Spring Boot application is running under normal conditions.

- **Steps:**
  1. Open the webpage that displays available creative spaces.
  2. Measure the time required to load the listings.
  3. Repeat the test under normal application use.

- **Expected Outcome:** Creative space listings load within 3 seconds.

- **Test Status:** Not yet measured.

**Scenario P2: Available Time Slots Load Within 3 Seconds**

- **Setup:** StudioShare is running with creative space and availability information.

- **Steps:**
  1. Open a creative space listing.
  2. Request its available time slots.
  3. Measure the response time.
  4. Repeat the test under normal application use.

- **Expected Outcome:** Available time slots load within 3 seconds.

- **Test Status:** Not yet measured.

### Security & Privacy Requirements

**Scenario S1: Provider Access Control**

- **Setup:** A Provider and Customer account exist.

- **Steps:**
  1. Access the StudioShare application using a Customer account.
  2. Attempt to access Provider-only functionality.
  3. Attempt to view or modify Provider booking information.
  4. Observe whether the application restricts access.

- **Expected Outcome:**
  - Customers cannot access or modify another user's Provider information.
  - Provider-specific functionality is restricted to authorized users.
  - Unauthorized changes are not saved.

- **Test Status:** Not yet verified.

**Scenario S2: Provider Booking Ownership**

- **Setup:** Two providers have separate creative space listings and bookings.

- **Steps:**
  1. Access the Provider booking-management functionality.
  2. Attempt to view bookings belonging to another provider.
  3. Attempt to modify a booking belonging to another provider.
  4. Observe whether the application prevents unauthorized access.

- **Expected Outcome:**
  - Providers can access only their authorized booking information.
  - Providers cannot modify bookings belonging to other providers.
  - Unauthorized booking updates are rejected.

- **Test Status:** Not yet verified.

### Usability Requirements

**Scenario U1: Provider Creates a Studio Listing**

- **Setup:** StudioShare is running, and the Provider Dashboard is accessible.

- **Steps:**
  1. Open the Provider Dashboard.
  2. Select Create Listing.
  3. Enter the required studio information.
  4. Submit the listing.
  5. Verify that the application displays a success message.
  6. Verify that the new listing can be retrieved.

- **Expected Outcome:** The Provider can create a listing using clear and understandable steps.

- **Test Status:** Core creation workflow tested previously; formal usability observation pending.

**Scenario U2: Provider Manages a Booking**

- **Setup:** Provider P1 has an existing pending booking.

- **Steps:**
  1. Open the Provider Dashboard.
  2. Select Manage Bookings.
  3. Enter the Provider ID.
  4. View the available bookings.
  5. Select a booking status.
  6. Submit the update.
  7. Confirm that the application displays the updated status.

- **Expected Outcome:** The Provider can view bookings and manage reservation statuses through an understandable interface.

- **Test Status:** Functional workflow PASSED; formal usability observation pending.

---

## Test Summary

| Test | Result |
|---|---|
| Create Studio Listing | Previously tested |
| Edit Studio Listing | Previously tested |
| View Provider Bookings | PASSED |
| Confirm Booking #3 | PASSED |
| Cancel Booking #4 | PASSED |
| Verify Booking #3 in PostgreSQL | PASSED |
| Verify Booking #4 in PostgreSQL | PASSED |
| Customer Use Cases | Pending partner verification |
| Performance Requirements | Pending measurement |
| Security and Privacy Requirements | Pending verification |
| Usability Requirements | Functional checks completed; formal review pending |

---

## Final Notes

StudioShare uses Spring Boot, Java, FreeMarker, Spring Data JPA, and Neon PostgreSQL.

Bruno was used to test the backend booking API. The Provider webpages were used to demonstrate listing and booking-management functionality.

Booking status changes were verified directly in Neon PostgreSQL.

The Customer scenarios must be completed and verified by the team member responsible for Customer functionality.

The security requirements involving authentication, account ownership, and role-based access control must also be checked before the final presentation.

---