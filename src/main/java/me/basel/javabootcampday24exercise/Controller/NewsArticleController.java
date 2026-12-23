package me.basel.javabootcampday24exercise.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.basel.javabootcampday24exercise.Api.ApiResponse;
import me.basel.javabootcampday24exercise.Model.NewsArticle;
import me.basel.javabootcampday24exercise.Service.NewsArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllNewsArticles() {
        List<NewsArticle> allNewsArticles = newsArticleService.getAllNewsArticles();
        return ResponseEntity.status(200).body(allNewsArticles);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isCreated = newsArticleService.addNewsArticle(newsArticle);
        if (isCreated) {
            return ResponseEntity.status(200).body(new ApiResponse("News article added successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("News article with that ID already exists"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = newsArticleService.updateNewsArticle(id, newsArticle);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("News article updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("News article with that ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id) {
        boolean isDeleted = newsArticleService.deleteNewsArticle(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("News article deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("News article with that ID not found"));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable String id) {
        int publishStatus = newsArticleService.publishNewsArticle(id);
        return switch (publishStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("News article published successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("News article already published"));
            default -> ResponseEntity.status(400).body(new ApiResponse("News article with that ID not found"));
        };
    }

    @GetMapping("/get-all-published")
    public ResponseEntity<?> getAllPublishedNewsArticles() {
        List<NewsArticle> allPublishedNewsArticles = newsArticleService.getAllPublishedNewsArticles();
        return ResponseEntity.status(200).body(allPublishedNewsArticles);
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getNewsArticlesByCategory(@PathVariable String category) {
        List<NewsArticle> newsArticlesByCategory = newsArticleService.getNewsArticlesByCategory(category);
        if (newsArticlesByCategory.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("News articles by that category is empty"));
        }

        return ResponseEntity.status(200).body(newsArticlesByCategory);
    }
}
