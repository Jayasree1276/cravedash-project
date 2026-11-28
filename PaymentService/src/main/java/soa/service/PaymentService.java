
package soa.service;

import java.util.*;

import org.springframework.stereotype.Service;

import soa.model.Payment;
import soa.repository.PaymentRepository;

@Service
public class PaymentService {

    PaymentRepository PR;

    public PaymentService(PaymentRepository PR) {
        this.PR = PR;
    }

    // Make Payment
    public Object makePayment(Payment payment) {

        Map<String, Object> response = new HashMap<>();

        if (payment.getOrderId() == null ||
            payment.getUserId() == null ||
            payment.getAmount() <= 0 ||
            !Double.isFinite(payment.getAmount())) {

            response.put("code", 400);
            response.put("message", "Invalid payment details");
            return response;
        }

        if (PR.existsByOrderId(payment.getOrderId())) {
            throw new RuntimeException("Payment already exists for this order");
        }

        payment.setStatus("SUCCESS");

        PR.save(payment);

        response.put("code", 200);
        response.put("paymentId", payment.getPaymentId());
        response.put("status", payment.getStatus());
        response.put("message", "Payment successful");

        return response;
    }

    // Get All Payments
    public List<Payment> getAllPayments() {
        return PR.findAll();
    }

    // Get Payment By ID
    public Optional<Payment> getPayment(Long id) {
        return PR.findById(id);
    }

    // Get Payment By Order ID
    public Optional<Payment> getPaymentByOrder(Long orderId) {
        return PR.findByOrderId(orderId);
    }

    // Get Customer Payment History
    public List<Payment> getPaymentHistory(Long userId) {
        return PR.findByUserId(userId);
    }

    // Refund Payment
    public Object refundPayment(Long id) {

        Map<String, Object> response = new HashMap<>();

        Optional<Payment> result = PR.findById(id);

        if (result.isEmpty()) {
            response.put("code", 404);
            response.put("message", "Payment not found");
            return response;
        }

        Payment payment = result.get();

        if (!"SUCCESS".equals(payment.getStatus())) {
            response.put("code", 400);
            response.put("message", "Only successful payments can be refunded");
            return response;
        }

        payment.setStatus("REFUNDED");
        PR.save(payment);

        response.put("code", 200);
        response.put("message", "Refund successful");
        response.put("paymentId", id);
        response.put("status", "REFUNDED");

        return response;
    }
}
