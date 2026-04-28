package com.news.service;

import com.news.crawler.CrawlerManager;
import com.news.domain.Category;
import com.news.domain.News;
import com.news.domain.Region;
import com.news.repository.NewsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NewsService {

    private static final Logger log = LoggerFactory.getLogger(NewsService.class);

    private final NewsRepository newsRepository;
    private final CrawlerManager crawlerManager;

    public NewsService(NewsRepository newsRepository, CrawlerManager crawlerManager) {
        this.newsRepository = newsRepository;
        this.crawlerManager = crawlerManager;
    }

    @Transactional
    public void collectAndSave() {
        List<News> collected = crawlerManager.collectAll();
        int saved = 0;
        for (News news : collected) {
            if (!newsRepository.existsByUrl(news.getUrl())) {
                newsRepository.save(news);
                saved++;
            }
        }
        log.info("뉴스 저장 완료: {}건 신규 저장 (총 수집 {}건)", saved, collected.size());
    }

    @Transactional(readOnly = true)
    public Page<News> search(String category, String region, String keyword, Pageable pageable) {
        Category cat = parseCategory(category);
        Region reg = parseRegion(region);
        String kw = (keyword != null && !keyword.isBlank()) ? keyword.trim() : null;
        return newsRepository.search(cat, reg, kw, pageable);
    }

    @Transactional(readOnly = true)
    public News findById(Long id) {
        return newsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("뉴스를 찾을 수 없습니다. id=" + id));
    }

    @Transactional
    public News findByIdAndIncrementViewCount(Long id) {
        News news = newsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("뉴스를 찾을 수 없습니다. id=" + id));
        news.incrementViewCount();
        return news;
    }

    @Transactional(readOnly = true)
    public List<News> findPopular() {
        return newsRepository.findTop5ByOrderByViewCountDesc();
    }

    private Category parseCategory(String value) {
        if (value == null || value.isBlank()) return null;
        try {
            return Category.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private Region parseRegion(String value) {
        if (value == null || value.isBlank()) return null;
        try {
            return Region.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
