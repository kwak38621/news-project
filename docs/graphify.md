# 📊 News Aggregator — Graphify

> 프로젝트 전체 구조와 의존관계를 그래프로 표현한 개발 가이드

---

## 1. 전체 시스템 흐름

```mermaid
flowchart TD
    subgraph External["🌐 외부 뉴스 소스"]
        YN["연합뉴스"]
        NV["네이버뉴스"]
        BBC["BBC"]
        RT["Reuters"]
    end

    subgraph Backend["🌿 Spring Boot (backend/)"]
        direction TB
        CR["Crawler\n(Jsoup)"]
        MK["MockDataProvider\n(fallback)"]
        SV["NewsService"]
        SC["Scheduler\n(@Scheduled 1h)"]
        REPO["NewsRepository\n(JPA)"]
        CTL["NewsController\n(REST API)"]
        DB[("H2 DB")]

        SC -->|"주기 실행"| CR
        SC -->|"시작 시 실행"| CR
        CR -->|"실패 시"| MK
        CR --> SV
        MK --> SV
        SV --> REPO
        REPO <--> DB
        CTL --> SV
    end

    subgraph Frontend["⚛️ React (frontend/)"]
        direction TB
        APP["App.jsx"]
        HP["HomePage"]
        DP["DetailPage"]
        CTX["NewsContext\n(전역 상태)"]
        APIFN["api/\n(axios)"]
        NL["NewsList"]
        NC["NewsCard"]
        CT["CategoryTab"]
        SB["SearchBar"]
        SK["SkeletonCard"]
        RF["RegionFilter"]

        APP --> HP
        APP --> DP
        HP --> CT
        HP --> SB
        HP --> RF
        HP --> NL
        NL --> NC
        NL --> SK
        HP --> CTX
        DP --> CTX
        CTX --> APIFN
    end

    External --> CR
    APIFN -->|"GET /api/news"| CTL
    CTL -->|"JSON"| APIFN
```

---

## 2. 백엔드 모듈 의존 그래프

```mermaid
graph LR
    subgraph api["api/"]
        NewsController
    end

    subgraph service["service/"]
        NewsService
        CrawlerScheduler
    end

    subgraph crawler["crawler/"]
        CrawlerManager
        DomesticCrawler
        InternationalCrawler
    end

    subgraph mock["mock/"]
        MockDataProvider
    end

    subgraph repository["repository/"]
        NewsRepository
    end

    subgraph domain["domain/"]
        News["News (Entity)"]
        Category["Category (Enum)"]
        Region["Region (Enum)"]
    end

    NewsController --> NewsService
    NewsService --> NewsRepository
    NewsService --> CrawlerManager
    CrawlerScheduler --> CrawlerManager
    CrawlerManager --> DomesticCrawler
    CrawlerManager --> InternationalCrawler
    CrawlerManager -->|"실패 시"| MockDataProvider
    NewsRepository --> News
    News --> Category
    News --> Region
    DomesticCrawler --> News
    InternationalCrawler --> News
    MockDataProvider --> News
```

---

## 3. 프론트엔드 컴포넌트 트리

```mermaid
graph TD
    App --> Router

    Router --> HomePage
    Router --> DetailPage

    HomePage --> CategoryTab
    HomePage --> RegionFilter
    HomePage --> SearchBar
    HomePage --> NewsList

    NewsList -->|"로딩 중"| SkeletonCard
    NewsList -->|"데이터 있음"| NewsCard

    NewsCard -->|"클릭"| DetailPage

    DetailPage --> NewsDetail

    subgraph context["Context / State"]
        NewsContext
        useNews["useNews (hook)"]
    end

    HomePage -.->|"사용"| useNews
    DetailPage -.->|"사용"| useNews
    useNews --> NewsContext
    NewsContext --> axiosInstance["api/index.js\n(axios)"]
```

---

## 4. 데이터 흐름 (크롤링 → 화면)

```mermaid
sequenceDiagram
    participant SC as Scheduler
    participant CM as CrawlerManager
    participant DC as DomesticCrawler
    participant IC as InternationalCrawler
    participant MK as MockDataProvider
    participant SV as NewsService
    participant DB as H2 DB
    participant CTL as NewsController
    participant UI as React (Frontend)

    SC->>CM: 1시간마다 실행
    CM->>DC: 국내 뉴스 크롤링
    CM->>IC: 해외 뉴스 크롤링

    alt 크롤링 성공
        DC-->>CM: List<News>
        IC-->>CM: List<News>
    else 크롤링 실패
        CM->>MK: fallback 요청
        MK-->>CM: Mock List<News>
    end

    CM->>SV: 수집된 뉴스 전달
    SV->>DB: 저장 (중복 제거)

    UI->>CTL: GET /api/news?category=IT&region=domestic
    CTL->>SV: 조회 요청
    SV->>DB: 쿼리
    DB-->>SV: List<News>
    SV-->>CTL: List<NewsDto>
    CTL-->>UI: JSON 응답
```

---

## 5. REST API 맵

```mermaid
graph LR
    subgraph Endpoints["REST API Endpoints"]
        E1["GET /api/news\n?page&size"]
        E2["GET /api/news/{id}"]
        E3["GET /api/news\n?category=IT"]
        E4["GET /api/news\n?keyword=검색어"]
        E5["GET /api/news\n?region=domestic"]
        E6["GET /api/categories"]
    end

    subgraph Response["응답"]
        R1["NewsPageDto\n(content, totalPages, ...)"]
        R2["NewsDetailDto\n(title, content, imageUrl, ...)"]
        R3["List<CategoryDto>"]
    end

    E1 --> R1
    E2 --> R2
    E3 --> R1
    E4 --> R1
    E5 --> R1
    E6 --> R3
```

---

## 6. 엔티티 관계 (ERD)

```mermaid
erDiagram
    NEWS {
        Long id PK
        String title
        String content
        String url
        String imageUrl
        String source
        String category
        String region
        LocalDateTime publishedAt
        LocalDateTime createdAt
    }
```

> 현재 단일 테이블 구조. 추후 `SOURCE`, `BOOKMARK`, `USER` 테이블 추가 가능.

---

## 7. 디렉토리 → 파일 구조

```mermaid
graph TD
    ROOT["news_project/"]

    ROOT --> BE["backend/"]
    ROOT --> FE["frontend/"]
    ROOT --> DOCS["docs/"]

    BE --> BG["build.gradle"]
    BE --> BSRC["src/main/java/com/news/"]
    BE --> BRES["src/main/resources/application.yml"]

    BSRC --> BCR["crawler/\nCrawlerManager\nDomesticCrawler\nInternationalCrawler"]
    BSRC --> BDO["domain/\nNews\nCategory\nRegion"]
    BSRC --> BRP["repository/\nNewsRepository"]
    BSRC --> BSV["service/\nNewsService\nCrawlerScheduler"]
    BSRC --> BAP["api/\nNewsController"]
    BSRC --> BMK["mock/\nMockDataProvider"]

    FE --> FPJ["package.json"]
    FE --> FSRC["src/"]

    FSRC --> FCOMP["components/\nNewsCard\nCategoryTab\nSearchBar\nSkeletonCard\nRegionFilter"]
    FSRC --> FPG["pages/\nHomePage\nDetailPage"]
    FSRC --> FCT["context/\nNewsContext.jsx"]
    FSRC --> FAPI["api/\nindex.js (axios)"]
    FSRC --> FAPP["App.jsx"]

    DOCS --> GR["graphify.md ← 현재 문서"]
    DOCS --> SP["superpowers/specs/\n2026-04-24-design.md"]
```

---

## 8. 개발 순서 가이드

```mermaid
flowchart LR
    S1["1️⃣ Gradle 세팅\nbuild.gradle\napplication.yml"]
    S2["2️⃣ Domain\nNews Entity\nCategory / Region Enum"]
    S3["3️⃣ Repository\nNewsRepository\n(JPA)"]
    S4["4️⃣ Mock 데이터\nMockDataProvider"]
    S5["5️⃣ Crawler\nDomesticCrawler\nInternationalCrawler\nCrawlerManager"]
    S6["6️⃣ Service + Scheduler\nNewsService\nCrawlerScheduler"]
    S7["7️⃣ REST API\nNewsController\nNewsDto"]
    S8["8️⃣ React 초기 세팅\nVite + Axios\nNewsContext"]
    S9["9️⃣ UI 컴포넌트\nCategoryTab\nSearchBar\nNewsCard\nSkeletonCard"]
    S10["🔟 페이지 조립\nHomePage\nDetailPage"]

    S1 --> S2 --> S3 --> S4 --> S5 --> S6 --> S7 --> S8 --> S9 --> S10
```
