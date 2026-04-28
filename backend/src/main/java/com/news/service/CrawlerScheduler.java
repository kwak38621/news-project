package com.news.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CrawlerScheduler {

    private static final Logger log = LoggerFactory.getLogger(CrawlerScheduler.class);

    private final NewsService newsService;

    public CrawlerScheduler(NewsService newsService) {
        this.newsService = newsService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onStartup() {
        log.info("서버 시작 — 초기 뉴스 수집 시작");
        newsService.collectAndSave();
    }

    @Scheduled(cron = "0 0 * * * *")
    public void scheduledCrawl() {
        log.info("정기 크롤링 시작 (1시간 간격)");
        newsService.collectAndSave();
    }
}
