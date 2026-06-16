package com.ecommerce.orderservice.exception;

public class DuplicateOrderException extends RuntimeException {

    public DuplicateOrderException(String orderCode) {
        super("Order already exists with code: " + orderCode);
    }
}
