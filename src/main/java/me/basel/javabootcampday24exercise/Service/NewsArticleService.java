package me.basel.javabootcampday24exercise.Service;

import me.basel.javabootcampday24exercise.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class NewsArticleService {

    private final List<NewsArticle> newsArticles = new ArrayList<>();

    public List<NewsArticle> getAllNewsArticles() {
        return newsArticles;
    }

    public boolean addNewsArticle(NewsArticle newsArticle) {
        for (NewsArticle article : newsArticles) {
            if (article.getId().equals(newsArticle.getId())) {
                return false;   // news article with that ID already exists, to prevent duplicate IDs
            }
        }

        // just in case the user entered something else
        newsArticle.setPublished(false);
        newsArticle.setPublishDate(null);

        newsArticles.add(newsArticle);
        return true;
    }

    public boolean updateNewsArticle(String id, NewsArticle newsArticle) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equals(id)) {
                newsArticle.setId(id);  // just to make sure the newsArticle ID from the user matches the old newsArticle ID
                newsArticles.set(i, newsArticle);
                return true;
            }
        }

        return false;
    }

    public boolean deleteNewsArticle(String id) {
        for (NewsArticle article : newsArticles) {
            if (article.getId().equals(id)) {
                newsArticles.remove(article);
                return true;
            }
        }
        return false;
    }

    /*
    1 => published
    2 => already published
    -1 => id not found
     */
    public int publishNewsArticle(String id) {
        for (NewsArticle article : newsArticles) {
            if (article.getId().equals(id)) {
                if (article.isPublished()) {
                    return 2;
                }

                article.setPublished(true);
                article.setPublishDate(LocalDate.now());    // set publish date to the current date
                return 1;
            }
        }
        return -1;
    }

    public List<NewsArticle> getAllPublishedNewsArticles() {
        List<NewsArticle> allPublishedNewsArticles = new ArrayList<>();
        for (NewsArticle article : newsArticles) {
            if (article.isPublished()) {
                allPublishedNewsArticles.add(article);
            }
        }
        return allPublishedNewsArticles;
    }

    public List<NewsArticle> getNewsArticlesByCategory(String category) {
        List<NewsArticle> newsArticlesByCategory = new ArrayList<>();
        for (NewsArticle article : newsArticles) {
            if (article.getCategory().equalsIgnoreCase(category)) {
                newsArticlesByCategory.add(article);
            }
        }
        return newsArticlesByCategory;
    }
}
