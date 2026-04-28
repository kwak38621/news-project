package com.news.service;

import com.news.domain.News;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SummaryService {

    private final ConcurrentHashMap<Long, String> cache = new ConcurrentHashMap<>();

    public boolean isEnabled() {
        return true;
    }

    public String summarize(News news) {
        return cache.computeIfAbsent(news.getId(), id -> extract(news.getContent()));
    }

    private String extract(String content) {
        if (content == null || content.isBlank()) return "";

        String[] sentences = content.split("(?<=[.!?。])\\s+");

        List<String> result = new ArrayList<>();
        for (String s : sentences) {
            String trimmed = s.trim();
            if (!trimmed.isEmpty()) {
                result.add("• " + trimmed);
                if (result.size() == 3) break;
            }
        }

        if (result.isEmpty()) {
            return "• " + content.substring(0, Math.min(content.length(), 100)).trim();
        }

        return String.join("\n", result);
    }
}
