
package com.omniserve.orderprocessingservice.exeption;

public class  OrderNotFound extends RuntimeException {
    public  OrderNotFound(String message) {
        super(message);
    }
}

