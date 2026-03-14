package com.ecommerce.order.validation;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderProduct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class OrderValidator {

    public void validateOrderDetails(Order order) {
        Objects.requireNonNull(order, "Order must not be null");

        String name = order.getCustomerName();
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer Name must not be empty");
        }

        List<OrderProduct> products = order.getProducts();
        if (products == null || products.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one product");
        }

        for (int i = 0; i < products.size(); i++) {
            validateProductDetails(products.get(i), i);
        }
    }

    public void validateProductDetails(OrderProduct p, int index) {
        if (p == null) {
            throw new IllegalArgumentException("Product at index " + index + " must not be null");
        }
        String productName = p.getProductName();
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product Name must not be empty for product at index " + index);
        }
        Integer qty = p.getQuantity();
        if (qty == null || qty <= 0) {
            throw new IllegalArgumentException("Quantity must be > 0 for product at index " + index);
        }
        Double price = p.getPrice();
        if (price == null || price < 0.0) {
            throw new IllegalArgumentException("Price must be >= 0 for product at index " + index);
        }
    }

    public void validateOrderId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Order ID: " + id);
        }
    }
}
