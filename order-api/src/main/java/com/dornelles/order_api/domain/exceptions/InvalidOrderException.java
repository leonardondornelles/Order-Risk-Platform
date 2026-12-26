package com.dornelles.order_api.domain.exceptions;

public class InvalidOrderException extends RuntimeException {
    public InvalidOrderException(String message){
        super(message);
    }
}
