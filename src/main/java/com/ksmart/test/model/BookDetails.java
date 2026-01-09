package com.ksmart.test.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.UUID;

@Entity(name = "book_details")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String isbn;
    private String title;
    private String author;
    private Double price;
    private Integer publishedYear;

}
