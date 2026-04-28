package com.news.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "news", indexes = {
        @Index(name = "idx_news_category", columnList = "category"),
        @Index(name = "idx_news_region", columnList = "region"),
        @Index(name = "idx_news_published_at", columnList = "publishedAt")
})
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false, unique = true, length = 1000)
    private String url;

    @Column(length = 1000)
    private String imageUrl;

    @Column(nullable = false, length = 100)
    private String source;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Region region;

    private LocalDateTime publishedAt;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private int viewCount = 0;

    protected News() {}

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    private News(Builder builder) {
        this.title = builder.title;
        this.content = builder.content;
        this.url = builder.url;
        this.imageUrl = builder.imageUrl;
        this.source = builder.source;
        this.category = builder.category;
        this.region = builder.region;
        this.publishedAt = builder.publishedAt;
        this.viewCount = 0;
    }

    public static Builder builder() { return new Builder(); }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getUrl() { return url; }
    public String getImageUrl() { return imageUrl; }
    public String getSource() { return source; }
    public Category getCategory() { return category; }
    public Region getRegion() { return region; }
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public int getViewCount() { return viewCount; }
    public void incrementViewCount() { this.viewCount++; }

    public static class Builder {
        private String title;
        private String content;
        private String url;
        private String imageUrl;
        private String source;
        private Category category;
        private Region region;
        private LocalDateTime publishedAt;

        public Builder title(String title) { this.title = title; return this; }
        public Builder content(String content) { this.content = content; return this; }
        public Builder url(String url) { this.url = url; return this; }
        public Builder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public Builder source(String source) { this.source = source; return this; }
        public Builder category(Category category) { this.category = category; return this; }
        public Builder region(Region region) { this.region = region; return this; }
        public Builder publishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; return this; }
        public News build() { return new News(this); }
    }
}
