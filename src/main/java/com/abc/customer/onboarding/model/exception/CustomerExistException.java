package com.abc.customer.onboarding.model.exception;


public class CustomerExistException extends RuntimeException {

    public CustomerExistException()
    {
        super("You are already our customer. Please login our application first.");
    }
}
