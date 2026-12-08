package team._4.Studio.share;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByBooking_Service_ServiceIdOrderByIdDesc(Long serviceId);
    List<Review> findByBooking_Provider_ProviderIdOrderByIdDesc(Long providerId);
}
