package com.abc.customer.onboarding.model.exception;

import com.abc.customer.onboarding.model.response.OnboardingResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@RestControllerAdvice
public class CustomizedExceptionHandling extends ResponseEntityExceptionHandler {

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<?> handleValidationExceptions(ConstraintViolationException exception) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(OnboardingResponse.builder().message(exception.getConstraintViolations().stream().findFirst().isPresent() ? exception.getConstraintViolations().stream().findFirst().get().getMessageTemplate() : "Please check your inputs").build());
	}

    @ExceptionHandler(CustomerExistException.class)
    public ResponseEntity<OnboardingResponse> handleCustomerExistException(CustomerExistException exception) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(OnboardingResponse.builder().message(exception.getMessage()).build());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<OnboardingResponse> handleRuntimeException(RuntimeException exception) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(OnboardingResponse.builder().message(exception.getMessage()).build());
    }

}
