package com.ecommerce.order.validation;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderValidatorTest {

    private OrderValidator validator;

    @BeforeEach
    void setUp() {
        validator = new OrderValidator();
    }

    @Test
    void validateOrderDetails_ValidOrder_DoesNotThrow() {
        Order order = new Order();
        order.setCustomerName("John Doe");
        OrderProduct product = new OrderProduct();
        product.setProductName("Laptop");
        product.setQuantity(1);
        product.setPrice(999.99);
        order.setProducts(List.of(product));

        assertDoesNotThrow(() -> validator.validateOrderDetails(order));
    }

    @Test
    void validateOrderDetails_NullOrder_ThrowsException() {
        assertThrows(NullPointerException.class, () -> validator.validateOrderDetails(null));
    }

    @Test
    void validateOrderDetails_EmptyCustomerName_ThrowsException() {
        Order order = new Order();
        order.setCustomerName("   ");
        assertThrows(IllegalArgumentException.class, () -> validator.validateOrderDetails(order));
    }

    @Test
    void validateOrderDetails_EmptyProductList_ThrowsException() {
        Order order = new Order();
        order.setCustomerName("John Doe");
        order.setProducts(Collections.emptyList());
        assertThrows(IllegalArgumentException.class, () -> validator.validateOrderDetails(order));
    }

    @Test
    void validateProductDetails_InvalidQuantity_ThrowsException() {
        OrderProduct product = new OrderProduct();
        product.setProductName("Laptop");
        product.setQuantity(0); // Invalid
        product.setPrice(10.0);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> validator.validateProductDetails(product, 0));
        assertTrue(ex.getMessage().contains("Quantity must be > 0"));
    }
}
