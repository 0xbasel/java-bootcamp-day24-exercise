package me.basel.javabootcampday24exercise.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "ID can not be empty")
    private String id;

    @NotEmpty(message = "Title can not be empty")
    @Size(max = 100, message = "Title letters should be between 0 and 100")
    private String title;

    @NotEmpty(message = "Author can not be empty")
    @Size(min = 5, max = 20, message = "Author letters should be between 5 and 20")
    private String author;

    @NotEmpty(message = "Content can not be empty")
    @Size(min = 201, message = "Content letters should be more than 200 letters")
    private String content;

    @NotEmpty(message = "Category can not be empty")
    @Pattern(regexp = "^(politics|sports|technology)$", message = "Category should be politics or sports or technology")
    private String category;

    @NotEmpty(message = "Image url can not be empty")
    @Pattern(regexp = "^https?:\\/\\/[^\\s?#]+\\.(?:jpe?g|png|gif|webp|avif|svg|bmp|tiff)(?:[?#][^\\s]*)?$", message = "Image url should be a valid url")
    private String imageUrl;

    private boolean isPublished;    // initially false

    @PastOrPresent
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;  // initially null, until publish
}
