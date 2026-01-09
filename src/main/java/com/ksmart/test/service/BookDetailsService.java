package com.ksmart.test.service;

import com.ksmart.test.contract.BookDetailsRequest;
import com.ksmart.test.contract.BookDetailsResponse;
import com.ksmart.test.exception.BookNotFoundException;
import com.ksmart.test.exception.DuplicateIsbnException;
import com.ksmart.test.exception.InvalidPriceException;
import com.ksmart.test.model.BookDetails;
import com.ksmart.test.repository.BookDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookDetailsService {

    private final BookDetailsRepository bookDetailsRepository;
    private final ModelMapper modelMapper;

    public BookDetailsResponse addBookDetails(BookDetailsRequest bookDetailsRequest) {

        if (bookDetailsRepository.existsByIsbn(bookDetailsRequest.getIsbn())) {
            throw new DuplicateIsbnException(
                    "Book already exists with ISBN: " + bookDetailsRequest.getIsbn()
            );
        }

        BookDetails bookDetails = modelMapper.map(bookDetailsRequest, BookDetails.class);

        BookDetails savedBookDetails = bookDetailsRepository.save(bookDetails);

        return modelMapper.map(savedBookDetails, BookDetailsResponse.class);
    }


    public List<BookDetailsResponse> getAllBooks() {

        return bookDetailsRepository.findAll()
                .stream()
                .map(book ->
                        modelMapper.map(book, BookDetailsResponse.class))
                .toList();
    }

    public BookDetailsResponse getBookByIsbn(String isbn) {

        BookDetails bookDetails = bookDetailsRepository.findByIsbn(isbn)
                .orElseThrow(()-> new BookNotFoundException("Book not found with ISBN" + isbn));

        return modelMapper.map(bookDetails, BookDetailsResponse.class);
    }

    public BookDetailsResponse updateBook(BookDetailsRequest bookDetailsRequest, String isbn) {
        BookDetails existingBook = fetchBookByIsbn(isbn);

        if (bookDetailsRequest.getTitle() != null) {
            existingBook.setTitle(bookDetailsRequest.getTitle());
        }
        if (bookDetailsRequest.getAuthor() != null) {
            existingBook.setAuthor(bookDetailsRequest.getAuthor());
        }
        if (bookDetailsRequest.getPrice() != null) {
            if (bookDetailsRequest.getPrice() <= 0) {
                throw new InvalidPriceException("Book price must be greater than 0");
            }
            existingBook.setPrice(bookDetailsRequest.getPrice());
        }
        if (bookDetailsRequest.getPublishedYear() != null) {
            existingBook.setPublishedYear(bookDetailsRequest.getPublishedYear());
        }

        BookDetails updatedBook = bookDetailsRepository.save(existingBook);

        return modelMapper.map(updatedBook, BookDetailsResponse.class);

    }

    private BookDetails fetchBookByIsbn(String isbn) {
        return bookDetailsRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with ISBN: " + isbn));
    }

    public String deleteBook(String isbn) {

        BookDetails bookDetails = fetchBookByIsbn(isbn);

        bookDetailsRepository.delete(bookDetails);

        return "Book deleted successfully with ISBN: " + isbn;
    }
}
