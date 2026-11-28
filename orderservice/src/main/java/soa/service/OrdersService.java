
package soa.service;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import soa.model.OrderItems;
import soa.model.Orders;
import soa.repository.OrdersRepository;

@Service
public class OrdersService {

    OrdersRepository OR;
    DiscoveryClient DC;

    public OrdersService(OrdersRepository OR, DiscoveryClient DC) {
        this.OR = OR;
        this.DC = DC;
    }

    // Place Order and Process Payment
    public Object placeOrder(Orders orders) {

        Map<String, Object> response = new HashMap<>();

        try {

            // Validate order
            if (orders.getUserId() == null ||
                orders.getTotalAmount() <= 0 ||
                !Double.isFinite(orders.getTotalAmount())) {

                response.put("code", 400);
                response.put("message", "Invalid order details");
                return response;
            }

            // Set order items
            for (OrderItems item : orders.getItems()) {
                item.setOrders(orders);
            }

            // Initially set pending status
            orders.setStatus("PENDING_PAYMENT");

            // Save order first to generate order ID
            OR.save(orders);

            // Find Payment Service through Eureka
            List<ServiceInstance> services =
                    DC.getInstances("PAYMENTSERVICE");

            if (services.isEmpty()) {
                orders.setStatus("PAYMENT_SERVICE_UNAVAILABLE");
                OR.save(orders);

                response.put("code", 503);
                response.put("orderId", orders.getOrderId());
                response.put("status", orders.getStatus());
                response.put("message", "Payment service unavailable");
                return response;
            }

            ServiceInstance instance = services.get(0);

            String URL = instance.getUri() + "/api/payments";

            // Prepare payment details
            Map<String, Object> paymentData = new HashMap<>();

            paymentData.put("orderId", orders.getOrderId());
            paymentData.put("userId", orders.getUserId());
            paymentData.put("amount", orders.getTotalAmount());
            paymentData.put("paymentMethod", orders.getPaymentMethod());

            // Call Payment Service
            RestClient client = RestClient.create();

            Map paymentResponse = client.post()
                    .uri(URL)
                    .body(paymentData)
                    .retrieve()
                    .body(Map.class);

            // Check payment result
            if (paymentResponse != null &&
                "SUCCESS".equals(paymentResponse.get("status"))) {

                orders.setStatus("CONFIRMED");
                OR.save(orders);

                response.put("code", 200);
                response.put("orderId", orders.getOrderId());
                response.put("paymentId",
                        paymentResponse.get("paymentId"));
                response.put("paymentStatus", "SUCCESS");
                response.put("orderStatus", "CONFIRMED");
                response.put("message",
                        "Order placed and payment successful");

            } else {

                orders.setStatus("PAYMENT_FAILED");
                OR.save(orders);

                response.put("code", 400);
                response.put("orderId", orders.getOrderId());
                response.put("paymentStatus", "FAILED");
                response.put("orderStatus", "PAYMENT_FAILED");
                response.put("message", "Payment failed");
            }

        } catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // Get All Orders
    public Object getAllOrders() {

        Map<String, Object> response = new HashMap<>();

        try {
            response.put("code", 200);
            response.put("orders", OR.findAll());
        }
        catch (Exception e) {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }
 // Get Order By ID
    public Object getOrderById(Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            Orders order = OR.findById(id)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            response.put("code", 200);
            response.put("order", order);

        } catch (Exception e) {
            response.put("code", 404);
            response.put("message", e.getMessage());
        }

        return response;
    }
}
