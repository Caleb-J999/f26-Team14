package team._4.Studio.share;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudioActivityController {
    private final StudioListingService listings;
    private final BookingService bookings;
    private final ReviewService reviews;

    public StudioActivityController(StudioListingService listings, BookingService bookings, ReviewService reviews) {
        this.listings = listings;
        this.bookings = bookings;
        this.reviews = reviews;
    }

    @GetMapping("/spaces/{id}")
    String detail(@PathVariable Long id, Model model) {
        Service listing = listings.getServiceById(id).filter(space -> Boolean.TRUE.equals(space.getIsActive()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Space unavailable."));
        model.addAttribute("listing", listing);
        model.addAttribute("reviews", reviews.forListing(id));
        return "space-details";
    }

    @PostMapping("/my-bookings/{id}/review")
    String submitReview(@SessionAttribute(required = false) Long customerId, @PathVariable Long id,
                        @RequestParam String rating, @RequestParam String comment, RedirectAttributes flash) {
        if (customerId == null) {
            return "redirect:/login";
        }
        try {
            reviews.submit(customerId, id, Integer.parseInt(rating), comment);
            flash.addFlashAttribute("notice", "Your review was saved.");
        } catch (NumberFormatException exception) {
            flash.addFlashAttribute("error", "Select a rating from 1 to 5.");
        } catch (IllegalArgumentException exception) {
            flash.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/my-bookings";
    }

    @GetMapping("/provider/listings/{id}/availability")
    String availability(@SessionAttribute Long providerId, @PathVariable Long id, Model model) {
        model.addAttribute("listing", listings.getOwnedService(id, providerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Listing unavailable.")));
        model.addAttribute("windows", bookings.getAvailabilityByService(id).stream()
                .map(window -> Map.of("start", window.getStartTime().toString(),
                        "end", window.getEndTime().toString())).toList());
        return "provider-availability";
    }

    @PostMapping("/provider/listings/{id}/availability")
    String addAvailability(@SessionAttribute Long providerId, @PathVariable Long id,
                           @RequestParam String start, @RequestParam String end, RedirectAttributes flash) {
        try {
            bookings.addAvailability(providerId, id, LocalDateTime.parse(start), LocalDateTime.parse(end));
            flash.addFlashAttribute("notice", "Availability saved.");
        } catch (DateTimeParseException exception) {
            flash.addFlashAttribute("error", "Enter valid start and end times.");
        } catch (IllegalArgumentException exception) {
            flash.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/provider/listings/" + id + "/availability";
    }

    @GetMapping("/provider/bookings")
    String providerBookings(@SessionAttribute Long providerId, Model model) {
        LocalDateTime now = LocalDateTime.now();
        model.addAttribute("bookings", bookings.getBookingsByProvider(providerId).stream()
                .map(booking -> Map.of(
                        "id", booking.getBookingId(),
                        "title", booking.getService().getTitle(),
                        "customerId", booking.getCustomerId(),
                        "start", booking.getStartTime().toString(),
                        "end", booking.getEndTime().toString(),
                        "status", booking.getStatus() == null ? "Unknown" : booking.getStatus(),
                        "upcoming", booking.getEndTime().isAfter(now)))
                .toList());
        return "provider-bookings";
    }

    @PostMapping("/provider/bookings/{id}/status")
    String changeStatus(@SessionAttribute Long providerId, @PathVariable Long id,
                        @RequestParam String status, RedirectAttributes flash) {
        try {
            bookings.changeProviderBooking(providerId, id, status);
            flash.addFlashAttribute("notice", "Booking updated.");
        } catch (IllegalArgumentException exception) {
            flash.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/provider/bookings";
    }

    @GetMapping("/provider/reviews")
    String providerReviews(@SessionAttribute Long providerId, Model model) {
        model.addAttribute("reviews", reviews.forProvider(providerId));
        return "provider-reviews";
    }

    @PostMapping("/provider/reviews/{id}/reply")
    String reply(@SessionAttribute Long providerId, @PathVariable Long id,
                 @RequestParam String reply, RedirectAttributes flash) {
        try {
            reviews.reply(providerId, id, reply);
            flash.addFlashAttribute("notice", "Reply saved.");
        } catch (IllegalArgumentException exception) {
            flash.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/provider/reviews";
    }

    @GetMapping("/provider/statistics")
    String statistics(@SessionAttribute Long providerId, Model model) {
        List<Booking> records = bookings.getBookingsByProvider(providerId);
        List<Review> feedback = reviews.forProvider(providerId);
        model.addAttribute("bookingCount", records.size());
        model.addAttribute("customerCount", records.stream().map(Booking::getCustomerId).distinct().count());
        model.addAttribute("completedCount", records.stream()
                .filter(booking -> "COMPLETED".equals(booking.getStatus())).count());
        model.addAttribute("reviewCount", feedback.size());
        feedback.stream().mapToInt(Review::getRating).average()
                .ifPresent(value -> model.addAttribute("averageRating", value));
        return "provider-statistics";
    }
}
