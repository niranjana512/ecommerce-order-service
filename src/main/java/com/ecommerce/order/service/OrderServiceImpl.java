package com.ecommerce.order.service;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderStatus;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.validation.OrderValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderScheduler.class);

    private final OrderRepository repository;
    private final OrderValidator orderValidator;

    public OrderServiceImpl(OrderRepository repository, OrderValidator orderValidator) {
        this.repository = repository;
        this.orderValidator = orderValidator;
    }

    @Override
    public Order createOrder(Order order) {
        orderValidator.validateOrderDetails(order);

        log.info("Creating a new order for customer : {} and Order Details : {}", order.getCustomerName(), order);
        return repository.save(order);
    }

    @Override
    public Order updateStatus(Long id, String newStatus) {
        orderValidator.validateOrderId(id);
        var status = OrderStatus.fromString(newStatus);

        var order = getOrderById(id);
        if (order.getStatus() == status) {
            log.debug("Order ID : {} already has status {}, skipping update.", id, newStatus);
            return order;
        }

        log.info("Updating Order ID : {} status from {} to {}", order.getId(), order.getStatus(), newStatus);
        order.setStatus(status);
        return repository.save(order);
    }

    @Override
    public List<Order> getAllOrders(OrderStatus status) {
        return (status == null) ? repository.findAll() : repository.findByStatus(status);
    }

    @Override
    public Order getOrderById(Long id) {
        orderValidator.validateOrderId(id);

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Details not found with ID: " + id));
    }

    @Override
    public void cancelOrder(Long id) {
        orderValidator.validateOrderId(id);
        log.warn("Attempting to cancel order ID: {}", id);

        var order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Only PENDING orders can be cancelled.");
        }
        order.setStatus(OrderStatus.CANCELLED);
        repository.save(order);
    }
}
