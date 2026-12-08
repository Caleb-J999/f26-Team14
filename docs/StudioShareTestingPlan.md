# StudioShare Testing Plan

**Team** — Caleb James and Clay Hyka

**Version** — 1.0

**Purpose** — Verify the customer and provider requirements through the browser and confirm that changes persist in PostgreSQL.

## Actors and test data

| Label | Test data |
| --- | --- |
| P1 | Provider who owns the test recording studio |
| P2 | A different provider with a different listing |
| C1 | Customer who reserves the recording studio |
| C2 | A different customer who can read public reviews |
| S1 | A recording studio in Greensboro at $40.00 per hour |
| B1 | C1's one-hour reservation of S1 |
| R1 | C1's five-star review of B1 |

Use a dedicated PostgreSQL database or Neon branch. Pick an unused email per account and a future two-hour availability window. Use a separate browser session for each actor. For the completed reservation tests, allow B1's end time to pass or use a separate test fixture with a past confirmed reservation. Keep booking and review identifiers from the test run.

## Use cases

| Case | Steps | Expected outcome |
| --- | --- | --- |
| C-01 · Create and edit a customer profile | Register C1, sign in, open **My Profile**, update the phone number, save, and sign in again. Attempt to register another customer with C1's email. | C1 can sign in and the edited phone number persists. The duplicate registration shows an error. |
| C-02 · Customer US-1, browse and search active listings | After P-02, browse spaces. Search by Greensboro, the recording studio type, and the date with availability. Repeat with a date without availability and a nonexistent title. Open S1's details and availability. | The matching active listing shows its saved details, hourly price, and availability. An unmatched query shows an empty state. |
| C-03 · Customer US-2 and US-3, book a time slot and view history | As C1, reserve one hour inside S1's window. Open **My Bookings**. Try submitting an overlapping interval as C2 and an interval outside the window. | B1 is pending with a $40.00 total and remains visible to C1 after refresh. Both invalid reservations show an error and create no additional booking. |
| C-04 · Customer US-4, view reviews, and submit a review | After P-03 completes B1, submit a five-star review through **My Bookings**. Open S1's details as C2. Attempt another review for B1 and check a pending booking. | The review remains publicly visible after refresh. B1 accepts one review, and pending bookings provide no review form. |
| P-01 · Create, edit, and remove a provider profile | Register and sign in as P1. Edit the bio and reopen the page. At the end of the scenarios, remove P1's profile, then try signing in and browsing S1 as C2. | The bio persists. Removal signs P1 out, disables subsequent logins, and hides S1 from customers while existing reservation history remains. |
| P-02 · Provider US-1 and US-2, create and edit a listing and add availability | As P1, create S1, edit its description, then use **Availability** to add a future two-hour window. Try an overlapping window. Browse as C1. | S1 and its edited description appear to customers. The saved window is available for booking. The overlapping window is rejected. |
| P-03 · Provider US-3, manage reservations | Open **Bookings** as P1 after C-03. Confirm B1. Once its end time passes, mark it completed. For separate pending reservations, exercise Reject and, after confirming one, Cancel. | The dashboard shows bookings for P1's listings. C1 sees each saved status in **My Bookings**. Rejected and cancelled slots can be booked again if their window is still open. |
| P-04 · Reply to a review | Open **Reviews** as P1. Save a reply to R1. As C2, revisit S1's details. | The original rating and comment remain visible with the provider's reply after refresh. |
| P-05 · View customer statistics | As P1, open **Statistics** after completing B1 and receiving R1. Compare the figures against the provider's test data. Sign in as P2 and repeat. | Counts reflect the signed-in provider's reservations, unique customers, completions, and reviews. With only R1, P1's average is 5.0/5. P2's figures exclude P1's records. |

## Cross-cutting tests

| Requirement | Steps | Expected outcome |
| --- | --- | --- |
| Performance | With representative test listings and availability, use the browser Network panel to measure 10 normal requests each for Browse Spaces and the booking availability page. Record the request times and test conditions. | The listing and availability pages load within the SRS target of 3 seconds under normal use. |
| Persistence | Verify saved profiles, listing edits, B1, R1, and the reply. Restart the app against the same test database, sign in again, and check each result. | Saved changes survive app restart and remain visible to the appropriate actors. |
| Access and privacy | As C2, attempt to access C1's booking data and the provider dashboard. As P2, try opening S1's provider edit/availability pages and changing B1. Check that the public listing JSON omits contact information. | Private routes require the correct signed-in role and ownership. Requests leave other actors' records unchanged. |
| Form validation | Submit a missing title, an invalid price, a reversed booking interval, and an out-of-range review rating. Check a nonexistent listing. | The UI explains the invalid input or missing listing. Invalid requests leave stored data unchanged. |
| Usability | Ask a first-time customer to create a profile, find S1, and reserve a time. Ask a new provider to create a listing and add availability. Observe where either needs help. | Each user reaches the confirmation and can find the saved result using the browser navigation. Record time and any issues observed. |

Record the result, date, environment, tester, and any issue link for each case during the test run.

## Run the demonstration

1. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` for a PostgreSQL test database. A complete JDBC URL can carry the username and password. The app also accepts the existing `DATABASE_URL`, `DB_USERNAME`, and `DB_PASSWORD` settings. Use a dedicated Neon branch if your team is using Neon.
2. Start the app from `backend-api` with JDK 25 using `mvnw.cmd spring-boot:run` on Windows or `bash mvnw spring-boot:run` on macOS or Linux.
3. Open `http://localhost:8080`. Follow **Provider Dashboard** to create a provider account, list a space, and add availability. Create a customer account in another browser session and reserve that listing.
4. Use a past confirmed reservation on the test database when demonstrating review submission. Providers can mark confirmed reservations completed once their scheduled end times pass.

Provider profile removal deactivates the account and its listings while retaining reservation history. Older provider rows created before password-based sign-in may need credentials provisioned by the team. For a fresh demo, use the provider sign-up page.

## Verification performed

On December 5, 2026, a local PostgreSQL smoke test exercised both role sign-ups, profile edits, listing creation and editing, search by location/type/date, provider availability, reservation price and overlap checks, customer booking history, provider confirmation and completion, customer reviews, provider replies and statistics, cross-account access checks, and profile deactivation. The scheduled end time was moved into the past on the disposable database to exercise completion. Performance measurements under representative load and observed usability sessions remain unverified.


- **Neon booking and confirmation — PASS.** Booking #4 for customer #7 showed `CONFIRMED` in StudioShare and in Neon's `Primary` branch (`neondb`). The reservation times matched.

### Earlier provider milestone results

The provider milestone recorded successful listing creation and editing, viewing provider bookings, confirming a reservation, and cancelling a reservation. The team verified both status changes in PostgreSQL. These checks were recorded before the signed-in provider workflow was integrated. Follow the current scenarios above to retest with provider accounts.

## Final End-to-End Integration Test

**Test Date:** December 8, 2026

**Actors:** Provider and Customer

**Test Scenario:** Verify that a Provider can create a listing, offer availability, receive a Customer booking, and confirm the reservation.

**Test Steps:**
1. Register and log in as a Provider.
2. Create StudioShare Test Studio.
3. Verify the listing appears under My Listings.
4. Add availability for December 10, 2026, from 10:00 AM to 12:00 PM.
5. Log in as a Customer and locate StudioShare Test Studio.
6. Verify that the available time slot appears.
7. Submit a booking for the offered time.
8. Log back in as the Provider.
9. Verify Booking #5 appears with status PENDING.
10. Confirm Booking #5.

**Expected Result:** The booking is saved, appears in the Provider's bookings, and changes from PENDING to CONFIRMED.

**Actual Result:** Booking #5 was successfully created for Customer #2, with a total price of $150.00. The Provider received the booking and successfully changed its status to CONFIRMED.

**Test Status:** PASSED
