package com.ksmart.test.exception;

import com.ksmart.test.contract.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
@RequiredArgsConstructor
public class CustomGlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<Response<Object>> handleBookNotFoundException(
            BookNotFoundException ex) {
        return new ResponseEntity<>(
                Response.<Object>builder().payload(null).message(ex.getMessage()).build(),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateIsbnException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<Response<Object>> handleDuplicateIsbnException(
            DuplicateIsbnException ex) {
        return new ResponseEntity<>(
                Response.<Object>builder().payload(null).message(ex.getMessage()).build(),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidPriceException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<Response<Object>> handleInvalidPriceException(
            InvalidPriceException ex) {
        return new ResponseEntity<>(
                Response.<Object>builder().payload(null).message(ex.getMessage()).build(),
                HttpStatus.BAD_REQUEST);
    }
}
