package team._4.Studio.share;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long providerId,
            @RequestParam(required = false) Long serviceId,
            @org.springframework.web.bind.annotation.SessionAttribute(name = "customerId", required = false) Long customer,
            @org.springframework.web.bind.annotation.SessionAttribute(name = "providerId", required = false) Long provider) {
        List<Booking> records = customer != null
                ? service.getBookingsByCustomer(customer) : service.getBookingsByProvider(provider);
        return ResponseEntity.ok(records.stream()
                .filter(item -> customerId == null || customerId.equals(item.getCustomerId()))
                .filter(item -> providerId == null || providerId.equals(item.getProvider().getProviderId()))
                .filter(item -> serviceId == null || serviceId.equals(item.getService().getServiceId()))
                .toList());
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(
            @PathVariable Long id) {

        return service.getBookingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new booking
    @PostMapping
    public ResponseEntity<Booking> createBooking(
            @RequestBody Booking booking,
            @org.springframework.web.bind.annotation.SessionAttribute Long customerId) {
        if (booking.getService() == null) {
            return ResponseEntity.badRequest().build();
        }
        Booking savedBooking;
        try {
            savedBooking = service.createCustomerBooking(
                    booking.getService().getServiceId(), customerId, booking.getStartTime(), booking.getEndTime());
        } catch (IllegalArgumentException exception) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST,
                    exception.getMessage());
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBooking);
    }

    // Update booking status
    @PutMapping("/{id}/status")
    public ResponseEntity<Booking> updateBookingStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @org.springframework.web.bind.annotation.SessionAttribute Long providerId) {
        changeStatus(id, providerId, status);
        return service.getBookingById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable Long id, @org.springframework.web.bind.annotation.SessionAttribute Long providerId) {
        changeStatus(id, providerId, "CANCELLED");
        return ResponseEntity.noContent().build();
    }

    private void changeStatus(Long id, Long providerId, String status) {
        try {
            service.changeProviderBooking(providerId, id, status);
        } catch (IllegalArgumentException exception) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST,
                    exception.getMessage());
        }
    }
}
