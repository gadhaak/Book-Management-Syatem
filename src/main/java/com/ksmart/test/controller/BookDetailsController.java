package com.ksmart.test.controller;

import com.ksmart.test.contract.BookDetailsRequest;
import com.ksmart.test.contract.BookDetailsResponse;
import com.ksmart.test.contract.Response;
import com.ksmart.test.service.BookDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookDetailsController {

    private final BookDetailsService bookDetailsService;

    @PostMapping(path = "/add-book")
    public ResponseEntity<Response<BookDetailsResponse>> addBook(
           @Valid @RequestBody BookDetailsRequest bookDetailsRequest) {
        return new ResponseEntity<>(
                Response.<BookDetailsResponse>builder()
                        .payload(bookDetailsService.addBookDetails(bookDetailsRequest))
                        .message("Book details saved successfully")
                        .build(),
                HttpStatus.CREATED);
    }

    @GetMapping(path = "/get-all")
    public ResponseEntity<Response<List<BookDetailsResponse>>> getAllBooks() {
        return new ResponseEntity<>(
                Response.<List<BookDetailsResponse>>builder()
                        .payload(bookDetailsService.getAllBooks())
                        .message("Books fetched successfully")
                        .build(),
                HttpStatus.OK
        );
    }

    @GetMapping(path = "/get-by-isbn/{isbn}")
    public ResponseEntity<Response<BookDetailsResponse>> getBookByIsbn(
            @PathVariable String isbn){
        return new ResponseEntity<>(
                Response.<BookDetailsResponse>builder()
                        .payload(bookDetailsService.getBookByIsbn(isbn))
                        .message("Book with given ISBN fetched successfully")
                        .build(),
                HttpStatus.OK
        );
    }

    @PutMapping(path = "/update-by-isbn/{isbn}")
    public ResponseEntity<Response<BookDetailsResponse>> updateBookByIsbn(
           @RequestBody BookDetailsRequest bookDetailsRequest,
            @PathVariable String isbn){
        return new ResponseEntity<>(
                Response.<BookDetailsResponse>builder()
                        .payload(bookDetailsService.updateBook(bookDetailsRequest,isbn))
                        .message("Book updated successfully")
                        .build(),
                HttpStatus.OK
        );
    }

    @DeleteMapping(path = "/delete-by-isbn/{isbn}")
    public ResponseEntity<String> deleteBookByIsbn(
            @PathVariable String isbn) {
        return ResponseEntity.ok(bookDetailsService.deleteBook(isbn));
    }
}
