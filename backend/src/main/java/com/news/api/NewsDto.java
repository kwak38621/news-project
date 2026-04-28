package com.news.api;

import com.news.domain.News;
import java.time.LocalDateTime;

public class NewsDto {

    private final Long id;
    private final String title;
    private final String content;
    private final String url;
    private final String imageUrl;
    private final String source;
    private final String category;
    private final String categoryDisplayName;
    private final String region;
    private final String regionDisplayName;
    private final LocalDateTime publishedAt;
    private final LocalDateTime createdAt;
    private final int viewCount;

    public NewsDto(News news) {
        this.id = news.getId();
        this.title = news.getTitle();
        this.content = news.getContent();
        this.url = news.getUrl();
        this.imageUrl = news.getImageUrl();
        this.source = news.getSource();
        this.category = news.getCategory().name();
        this.categoryDisplayName = news.getCategory().getDisplayName();
        this.region = news.getRegion().name();
        this.regionDisplayName = news.getRegion().getDisplayName();
        this.publishedAt = news.getPublishedAt();
        this.createdAt = news.getCreatedAt();
        this.viewCount = news.getViewCount();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getUrl() { return url; }
    public String getImageUrl() { return imageUrl; }
    public String getSource() { return source; }
    public String getCategory() { return category; }
    public String getCategoryDisplayName() { return categoryDisplayName; }
    public String getRegion() { return region; }
    public String getRegionDisplayName() { return regionDisplayName; }
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public int getViewCount() { return viewCount; }
}
