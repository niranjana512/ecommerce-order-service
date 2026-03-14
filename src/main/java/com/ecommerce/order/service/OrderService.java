package com.ecommerce.order.service;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderStatus;

import java.util.List;

public interface OrderService {

    Order createOrder(Order order);

    Order updateStatus(Long id, String newStatus);

    Order getOrderById(Long id);

    List<Order> getAllOrders(OrderStatus status);

    void cancelOrder(Long id);
}
