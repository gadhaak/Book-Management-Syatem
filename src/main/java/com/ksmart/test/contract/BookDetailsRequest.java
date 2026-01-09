package com.ksmart.test.contract;

import com.ksmart.test.validators.ValidName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookDetailsRequest {

    @NotBlank(message = "ISBN cannot be blank")
    private String isbn;

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotBlank(message = "Author cannot be blank")
    @ValidName
    private String author;

    @Positive(message = "Price must be greater than zero")
    private Double price;

    private Integer publishedYear;

}
