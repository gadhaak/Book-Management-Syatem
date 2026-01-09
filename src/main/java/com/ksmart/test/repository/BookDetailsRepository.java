package com.ksmart.test.repository;

import com.ksmart.test.model.BookDetails;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BookDetailsRepository extends JpaRepository<BookDetails, UUID> {

    Optional<BookDetails> findByIsbn(String isbn);

    boolean existsByIsbn(@NotBlank(message = "ISBN cannot be blank") String isbn);
}
