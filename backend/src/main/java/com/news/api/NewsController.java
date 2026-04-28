package com.news.api;

import com.news.domain.Category;
import com.news.domain.News;
import com.news.service.NewsService;
import com.news.service.SummaryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class NewsController {

    private final NewsService newsService;
    private final SummaryService summaryService;

    public NewsController(NewsService newsService, SummaryService summaryService) {
        this.newsService = newsService;
        this.summaryService = summaryService;
    }

    @GetMapping("/news")
    public ResponseEntity<Page<NewsDto>> getNews(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("publishedAt").descending());
        Page<NewsDto> result = newsService.search(category, region, keyword, pageable)
                .map(NewsDto::new);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/news/popular")
    public ResponseEntity<List<NewsDto>> getPopular() {
        return ResponseEntity.ok(
            newsService.findPopular().stream().map(NewsDto::new).toList()
        );
    }

    @GetMapping("/news/{id}")
    public ResponseEntity<NewsDto> getNewsById(@PathVariable Long id) {
        return ResponseEntity.ok(new NewsDto(newsService.findByIdAndIncrementViewCount(id)));
    }

    @GetMapping("/news/{id}/summary")
    public ResponseEntity<Map<String, Object>> getSummary(@PathVariable Long id) {
        News news = newsService.findById(id);
        String summary = summaryService.summarize(news);
        return ResponseEntity.ok(Map.of(
                "id", id,
                "enabled", summaryService.isEnabled(),
                "summary", summary != null ? summary : ""
        ));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Map<String, String>>> getCategories() {
        List<Map<String, String>> categories = Arrays.stream(Category.values())
                .map(c -> Map.of("value", c.name(), "label", c.getDisplayName()))
                .toList();
        return ResponseEntity.ok(categories);
    }
}
