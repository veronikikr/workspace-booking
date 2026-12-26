package gr.kourkouta.workspacebooking.repository;

import gr.kourkouta.workspacebooking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
