package com.news.mock;

import com.news.domain.Category;
import com.news.domain.News;
import com.news.domain.Region;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class MockDataProvider {

    public List<News> getMockNews() {
        return List.of(
            News.builder()
                .title("[Mock] 국내 경제 성장률 2분기 연속 상승")
                .content("한국은행이 발표한 2분기 GDP 성장률이 전분기 대비 0.6% 상승했습니다.")
                .url("https://mock.news/domestic/economy/1")
                .imageUrl(null)
                .source("Mock뉴스")
                .category(Category.ECONOMY)
                .region(Region.DOMESTIC)
                .publishedAt(LocalDateTime.now().minusHours(1))
                .build(),

            News.builder()
                .title("[Mock] 국회 본회의 주요 법안 처리")
                .content("국회는 오늘 본회의를 열고 주요 민생 법안을 처리했습니다.")
                .url("https://mock.news/domestic/politics/1")
                .imageUrl(null)
                .source("Mock뉴스")
                .category(Category.POLITICS)
                .region(Region.DOMESTIC)
                .publishedAt(LocalDateTime.now().minusHours(2))
                .build(),

            News.builder()
                .title("[Mock] 국내 IT 기업 AI 서비스 출시")
                .content("주요 국내 IT 기업이 새로운 인공지능 기반 서비스를 선보였습니다.")
                .url("https://mock.news/domestic/it/1")
                .imageUrl(null)
                .source("Mock뉴스")
                .category(Category.IT)
                .region(Region.DOMESTIC)
                .publishedAt(LocalDateTime.now().minusHours(3))
                .build(),

            News.builder()
                .title("[Mock] UN Security Council Holds Emergency Meeting")
                .content("The United Nations Security Council convened an emergency session to discuss regional tensions.")
                .url("https://mock.news/international/world/1")
                .imageUrl(null)
                .source("Mock News International")
                .category(Category.WORLD)
                .region(Region.INTERNATIONAL)
                .publishedAt(LocalDateTime.now().minusHours(1))
                .build(),

            News.builder()
                .title("[Mock] Global Tech Giants Report Record Earnings")
                .content("Major technology companies announced record-breaking quarterly earnings amid strong AI demand.")
                .url("https://mock.news/international/it/1")
                .imageUrl(null)
                .source("Mock News International")
                .category(Category.IT)
                .region(Region.INTERNATIONAL)
                .publishedAt(LocalDateTime.now().minusHours(2))
                .build(),

            News.builder()
                .title("[Mock] Champions League Quarter-Finals Results")
                .content("Top European clubs battled in thrilling Champions League quarter-final matches.")
                .url("https://mock.news/international/sports/1")
                .imageUrl(null)
                .source("Mock News International")
                .category(Category.SPORTS)
                .region(Region.INTERNATIONAL)
                .publishedAt(LocalDateTime.now().minusHours(3))
                .build()
        );
    }
}
