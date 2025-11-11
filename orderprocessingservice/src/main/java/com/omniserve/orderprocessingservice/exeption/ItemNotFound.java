package com.omniserve.orderprocessingservice.exeption;

public class ItemNotFound extends RuntimeException {
    public ItemNotFound(String message) {
        super(message);
    }
}
