
package soa.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.cloud.client.discovery.DiscoveryClient;

import soa.model.Orders;
import soa.model.OrderItems;
import soa.repository.OrdersRepository;

class OrdersServiceTest {

    @Mock
    OrdersRepository OR;

    @Mock
    DiscoveryClient DC;

    @InjectMocks
    OrdersService OS;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllOrders() {

        List<Orders> orders = new ArrayList<>();
        orders.add(new Orders());

        when(OR.findAll()).thenReturn(orders);

        Object result = OS.getAllOrders();

        assertNotNull(result);
        verify(OR, times(1)).findAll();
    }

    @Test
    void testPlaceOrder() {

        Orders order = new Orders();

        order.setUserId(1L);
        order.setRestaurantId(1L);
        order.setTotalAmount(500.0);

        OrderItems item = new OrderItems();

        item.setItemId(1L);
        item.setName("Chicken Biryani");
        item.setQuantity(2);

        List<OrderItems> items = new ArrayList<>();
        items.add(item);

        order.setItems(items);

        // Mock Payment Service unavailable
        when(DC.getInstances("PAYMENTSERVICE"))
                .thenReturn(new ArrayList<>());

        Object result = OS.placeOrder(order);

        assertNotNull(result);

        // Order is saved before and after checking payment service
        verify(OR, times(2)).save(order);
    }

    @Test
    void testPlaceOrderWithMissingItems() {

        Orders order = new Orders();

        order.setUserId(1L);
        order.setRestaurantId(1L);
        order.setTotalAmount(500.0);

        order.setItems(null);

        Object result = OS.placeOrder(order);

        assertNotNull(result);

        verify(OR, never()).save(order);
    }
}
