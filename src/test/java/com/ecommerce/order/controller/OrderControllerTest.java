package com.ecommerce.order.controller;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    private Order sampleOrder;

    @BeforeEach
    void setUp() {
        sampleOrder = new Order();
        sampleOrder.setId(1L);
    }

    @Test
    void createOrder_ReturnsCreatedOrder() {
        when(orderService.createOrder(any(Order.class))).thenReturn(sampleOrder);

        ResponseEntity<Order> response = orderController.createOrder(sampleOrder);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(sampleOrder, response.getBody());
        verify(orderService, times(1)).createOrder(sampleOrder);
    }

    @Test
    void updateStatus_ReturnsUpdatedOrder() {
        String status = "SHIPPED";
        when(orderService.updateStatus(1L, status)).thenReturn(sampleOrder);

        ResponseEntity<Order> response = orderController.updateStatus(1L, status);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(sampleOrder, response.getBody());
        verify(orderService).updateStatus(1L, status);
    }

    @Test
    void getOrderById_ReturnsOrder() {
        when(orderService.getOrderById(1L)).thenReturn(sampleOrder);

        ResponseEntity<Order> response = orderController.getOrderById(1L);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(sampleOrder, response.getBody());
    }

    @Test
    void getAllOrders_ReturnsList() {
        List<Order> orders = Arrays.asList(sampleOrder);
        when(orderService.getAllOrders(null)).thenReturn(orders);

        ResponseEntity<List<Order>> response = orderController.getAllOrders(null);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void cancelOrder_ReturnsSuccessMessage() {
        doNothing().when(orderService).cancelOrder(1L);

        ResponseEntity<String> response = orderController.cancelOrder(1L);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Order cancelled successfully.", response.getBody());
        verify(orderService, times(1)).cancelOrder(1L);
    }
}
