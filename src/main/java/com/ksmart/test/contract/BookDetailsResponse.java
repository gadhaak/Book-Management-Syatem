package com.ksmart.test.contract;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BookDetailsResponse {

    private UUID id;

    private String isbn;
    private String title;
    private String author;
    private Double price;
    private Integer publishedYear;

}
