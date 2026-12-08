package team._4.Studio.share;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Service
public class ReviewService {
    private final ReviewRepository reviews;
    private final EntityManager entityManager;

    public ReviewService(ReviewRepository reviews, EntityManager entityManager) {
        this.reviews = reviews;
        this.entityManager = entityManager;
    }

    public List<Review> forListing(Long id) {
        return reviews.findByBooking_Service_ServiceIdOrderByIdDesc(id);
    }

    public List<Review> forProvider(Long id) {
        return reviews.findByBooking_Provider_ProviderIdOrderByIdDesc(id);
    }

    @Transactional
    public void submit(Long customerId, Long bookingId, int rating, String comment) {
        Booking booking = entityManager.find(Booking.class, bookingId, LockModeType.PESSIMISTIC_WRITE);
        if (booking == null || !booking.getCustomerId().equals(customerId)
                || !canReview(booking)) {
            throw new IllegalArgumentException("Choose one of your completed bookings without a review.");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Select a rating from 1 to 5.");
        }
        entityManager.persist(new Review(booking, rating, checkedText(comment)));
    }

    public boolean canReview(Booking booking) {
        return "COMPLETED".equals(booking.getStatus())
                && !booking.getEndTime().isAfter(LocalDateTime.now())
                && !reviews.existsById(booking.getBookingId());
    }

    @Transactional
    public void reply(Long providerId, Long reviewId, String reply) {
        Review review = reviews.findById(reviewId)
                .filter(item -> item.getBooking().getProvider().getProviderId().equals(providerId))
                .orElseThrow(() -> new IllegalArgumentException("Review not found."));
        review.setReply(checkedText(reply));
    }

    private String checkedText(String text) {
        String trimmed = text.strip();
        if (trimmed.isEmpty() || trimmed.length() > 1000) {
            throw new IllegalArgumentException("Enter between 1 and 1,000 characters.");
        }
        return trimmed;
    }
}
