
package soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import soa.model.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

    boolean existsByOrderId(Long orderId);

    Optional<Payment> findByOrderId(Long orderId);

    List<Payment> findByUserId(Long userId);
}
