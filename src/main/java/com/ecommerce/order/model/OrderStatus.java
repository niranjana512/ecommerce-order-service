package com.ecommerce.order.model;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum OrderStatus {

    PENDING,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED;

    public static OrderStatus fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("status must not be null. Allowed values: " + allowedValues());
        }

        var normalized = value.trim().toUpperCase();
        try {
            return OrderStatus.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid status '" + value + "'. Allowed values: " + allowedValues());
        }
    }

    private static String allowedValues() {
        return Arrays.stream(values()).map(Enum::name).collect(Collectors.joining(", "));
    }
}