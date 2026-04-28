package com.news.crawler;

import com.news.domain.Category;
import com.news.domain.News;
import com.news.domain.Region;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class InternationalCrawler {

    private static final Logger log = LoggerFactory.getLogger(InternationalCrawler.class);
    private static final int TIMEOUT_MS = 5000;
    private static final DateTimeFormatter RSS_DATE = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH);

    public List<News> crawl() {
        List<News> result = new ArrayList<>();
        result.addAll(crawlBBC());
        return result;
    }

    private List<News> crawlBBC() {
        List<News> news = new ArrayList<>();
        try {
            Document doc = Jsoup.connect("https://feeds.bbci.co.uk/news/rss.xml")
                    .timeout(TIMEOUT_MS)
                    .userAgent("Mozilla/5.0")
                    .get();

            Elements items = doc.select("item");
            for (Element item : items) {
                String title = item.select("title").text();
                String url = item.select("link").text();
                String description = item.select("description").text();

                if (title.isBlank() || url.isBlank()) continue;

                news.add(News.builder()
                        .title(title)
                        .content(description)
                        .url(url)
                        .imageUrl(extractImage(item))
                        .source("BBC")
                        .category(detectCategory(item))
                        .region(Region.INTERNATIONAL)
                        .publishedAt(parsePubDate(item))
                        .build());
            }
            log.info("BBC 크롤링 완료: {}건", news.size());
        } catch (Exception e) {
            log.warn("BBC 크롤링 실패: {}", e.getMessage());
        }
        return news;
    }

    private LocalDateTime parsePubDate(Element item) {
        String pubDate = item.select("pubDate").text();
        if (pubDate.isBlank()) return LocalDateTime.now();
        try {
            return ZonedDateTime.parse(pubDate, RSS_DATE).toLocalDateTime();
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }

    private Category detectCategory(Element item) {
        String category = item.select("category").text().toLowerCase();
        String title = item.select("title").text().toLowerCase();
        if (category.contains("sport") || title.contains("football") || title.contains("sport")) return Category.SPORTS;
        if (category.contains("tech") || category.contains("technology") || title.contains("ai") || title.contains("tech")) return Category.IT;
        if (category.contains("business") || category.contains("economy") || title.contains("economy")) return Category.ECONOMY;
        if (category.contains("politic") || title.contains("parliament") || title.contains("government")) return Category.POLITICS;
        return Category.WORLD;
    }

    private String extractImage(Element item) {
        // BBC uses <media:thumbnail url="..."/>
        var thumbnails = item.getElementsByTag("media:thumbnail");
        if (!thumbnails.isEmpty()) {
            String url = thumbnails.first().attr("url");
            if (!url.isBlank()) return url.replaceAll("/\\d+/", "/976/");
        }
        var mediaContent = item.getElementsByTag("media:content");
        if (!mediaContent.isEmpty()) {
            String url = mediaContent.first().attr("url");
            if (!url.isBlank()) return url;
        }
        Element enclosure = item.selectFirst("enclosure");
        if (enclosure != null && !enclosure.attr("url").isBlank()) return enclosure.attr("url");
        return null;
    }
}
