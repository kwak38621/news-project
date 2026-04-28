package com.news.crawler;

import com.news.domain.News;
import com.news.mock.MockDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CrawlerManager {

    private static final Logger log = LoggerFactory.getLogger(CrawlerManager.class);

    private final DomesticCrawler domesticCrawler;
    private final InternationalCrawler internationalCrawler;
    private final MockDataProvider mockDataProvider;

    public CrawlerManager(DomesticCrawler domesticCrawler,
                          InternationalCrawler internationalCrawler,
                          MockDataProvider mockDataProvider) {
        this.domesticCrawler = domesticCrawler;
        this.internationalCrawler = internationalCrawler;
        this.mockDataProvider = mockDataProvider;
    }

    public List<News> collectAll() {
        List<News> collected = new ArrayList<>();

        try {
            collected.addAll(domesticCrawler.crawl());
        } catch (Exception e) {
            log.error("국내 크롤러 오류: {}", e.getMessage());
        }

        try {
            collected.addAll(internationalCrawler.crawl());
        } catch (Exception e) {
            log.error("해외 크롤러 오류: {}", e.getMessage());
        }

        if (collected.isEmpty()) {
            log.warn("크롤링 결과 없음 — Mock 데이터로 fallback");
            return mockDataProvider.getMockNews();
        }

        log.info("크롤링 완료: 총 {}건 수집", collected.size());
        return collected;
    }
}
