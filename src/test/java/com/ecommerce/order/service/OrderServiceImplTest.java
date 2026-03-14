package com.ecommerce.order.service;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderStatus;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.validation.OrderValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private OrderValidator orderValidator;

    @InjectMocks
    private OrderServiceImpl orderService;

    private Order testOrder;

    @BeforeEach
    void setUp() {
        testOrder = new Order();
        testOrder.setId(1L);
        testOrder.setStatus(OrderStatus.PENDING);
        testOrder.setCustomerName("John Doe");
    }

    @Test
    void createOrder_ShouldSaveSuccessfully() {
        when(repository.save(any(Order.class))).thenReturn(testOrder);

        Order created = orderService.createOrder(testOrder);

        assertNotNull(created);
        verify(orderValidator).validateOrderDetails(testOrder);
        verify(repository).save(testOrder);
    }

    @Test
    void updateStatus_ShouldUpdateWhenStatusIsDifferent() {
        when(repository.findById(1L)).thenReturn(Optional.of(testOrder));
        when(repository.save(any(Order.class))).thenReturn(testOrder);

        Order updated = orderService.updateStatus(1L, "SHIPPED");

        assertEquals(OrderStatus.SHIPPED, updated.getStatus());
        verify(repository).save(testOrder);
    }

    @Test
    void getOrderById_ShouldReturnOrder_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(testOrder));

        Order found = orderService.getOrderById(1L);

        assertEquals(1L, found.getId());
        verify(orderValidator).validateOrderId(1L);
    }

    @Test
    void cancelOrder_ShouldCancel_WhenStatusIsPending() {
        when(repository.findById(1L)).thenReturn(Optional.of(testOrder));

        orderService.cancelOrder(1L);

        assertEquals(OrderStatus.CANCELLED, testOrder.getStatus());
        verify(repository).save(testOrder);
    }

    @Test
    void cancelOrder_ShouldThrowException_WhenStatusNotPending() {
        testOrder.setStatus(OrderStatus.SHIPPED);
        when(repository.findById(1L)).thenReturn(Optional.of(testOrder));

        assertThrows(IllegalStateException.class, () -> orderService.cancelOrder(1L));
        verify(repository, never()).save(any());
    }

}
