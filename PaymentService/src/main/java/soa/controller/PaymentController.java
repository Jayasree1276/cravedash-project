
package soa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import soa.model.Payment;
import soa.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    PaymentService PS;

    public PaymentController(PaymentService PS) {
        this.PS = PS;
    }

    // Make Payment
    @PostMapping
    public Object makePayment(@RequestBody Payment payment) {
        return PS.makePayment(payment);
    }

    // Get All Payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return PS.getAllPayments();
    }

    // Get Payment By ID
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPayment(@PathVariable Long id) {

        Optional<Payment> payment = PS.getPayment(id);

        if (payment.isPresent()) {
            return ResponseEntity.ok(payment.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Get Payment By Order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Payment> getPaymentByOrder(
            @PathVariable Long orderId) {

        Optional<Payment> payment = PS.getPaymentByOrder(orderId);

        if (payment.isPresent()) {
            return ResponseEntity.ok(payment.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Get Customer Payment History
    @GetMapping("/history/{userId}")
    public List<Payment> getPaymentHistory(
            @PathVariable Long userId) {

        return PS.getPaymentHistory(userId);
    }

    // Refund Payment
    @PostMapping("/{id}/refund")
    public Object refundPayment(@PathVariable Long id) {
        return PS.refundPayment(id);
    }
}
