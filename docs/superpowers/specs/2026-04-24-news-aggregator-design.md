# 뉴스 애그리게이터 웹 서비스 — 설계 문서

**작성일:** 2026-04-24  
**상태:** 승인됨

---

## 1. 프로젝트 개요

세계 각지의 뉴스를 한눈에 볼 수 있는 웹 애플리케이션.  
국내외 주요 뉴스 사이트를 주기적으로 크롤링해 수집하고, 카테고리별 탭과 키워드 검색으로 빠르게 탐색할 수 있도록 한다.

---

## 2. 기술 스택

### Backend
- **언어:** Java
- **프레임워크:** Spring Boot
- **빌드 툴:** Gradle
- **ORM:** JPA / Hibernate
- **DB:** H2 (인메모리, 추후 MySQL로 교체 가능)
- **크롤러:** Jsoup
- **스케줄러:** Spring `@Scheduled`

### Frontend
- **프레임워크:** React (Vite)
- **HTTP 클라이언트:** Axios
- **상태관리:** Context API (필요 시 Redux)
- **스타일:** 반응형 UI, 다크모드(선택)

---

## 3. 아키텍처

모노레포 구조 — 하나의 레포지토리 안에 `/backend`와 `/frontend`를 분리해 관리.  
Spring Boot는 REST API만 제공하고, React가 SPA로 화면을 담당한다.  
배포 시 React를 빌드해 Spring Boot `static/` 폴더에 복사하면 단일 서버로 서빙 가능하다.

```
브라우저(React SPA)
    ↕ REST API (JSON)
Spring Boot API 서버
    ↕ JPA
H2 DB  ←  크롤러(@Scheduled, 1시간 간격)
              ↑
         연합뉴스, 네이버뉴스 (국내)
         BBC, Reuters (해외)
```

---

## 4. 프로젝트 디렉토리 구조

```
news_project/
├── backend/
│   ├── src/main/java/com/news/
│   │   ├── crawler/          # Jsoup 크롤러 (국내/해외 각각 구현)
│   │   ├── domain/           # News 엔티티
│   │   ├── repository/       # JPA Repository
│   │   ├── service/          # 비즈니스 로직, 스케줄러
│   │   ├── api/              # REST 컨트롤러
│   │   └── mock/             # Mock 데이터 Fallback
│   ├── src/main/resources/
│   │   └── application.yml   # H2, 스케줄러, CORS 설정
│   └── build.gradle
│
├── frontend/
│   ├── src/
│   │   ├── components/       # NewsCard, CategoryTab, SearchBar, SkeletonCard
│   │   ├── pages/            # HomePage, DetailPage
│   │   ├── context/          # NewsContext (전역 상태)
│   │   ├── api/              # axios 인스턴스 및 API 함수
│   │   └── App.jsx
│   └── package.json
│
├── docs/
│   └── superpowers/specs/
│       └── 2026-04-24-news-aggregator-design.md
└── Claude.md
```

---

## 5. 데이터 모델

### News 엔티티

| 필드 | 타입 | 설명 |
|------|------|------|
| id | Long | PK |
| title | String | 기사 제목 |
| content | String | 기사 본문 (요약) |
| url | String | 원문 링크 |
| imageUrl | String | 대표 이미지 URL |
| source | String | 언론사명 |
| category | String | 카테고리 (정치, 경제, 사회, IT, 스포츠, 세계) |
| region | String | 지역 구분 (domestic / international) |
| publishedAt | LocalDateTime | 기사 발행일 |
| createdAt | LocalDateTime | 수집 시각 |

---

## 6. REST API 설계

| Method | Endpoint | 설명 |
|--------|----------|------|
| GET | `/api/news` | 뉴스 목록 (페이징) |
| GET | `/api/news/{id}` | 뉴스 상세 |
| GET | `/api/news?category=IT` | 카테고리 필터 |
| GET | `/api/news?keyword=검색어` | 키워드 검색 |
| GET | `/api/news?region=domestic` | 국내/해외 필터 |
| GET | `/api/categories` | 카테고리 목록 |

**응답 형식:** JSON  
**페이징:** `page`, `size` 쿼리 파라미터 사용

---

## 7. 주요 기능

### 필수 기능
- 최신 뉴스 리스트 (카테고리 탭)
- 국내 / 해외 필터
- 키워드 검색
- 뉴스 상세 보기 (제목, 본문, 이미지, 출처, 발행일)
- Skeleton UI 로딩
- Mock 데이터 Fallback (크롤링 실패 시 자동 전환)
- 반응형 UI

### 선택 기능 (추후 추가)
- 다크모드
- 북마크
- 인기 / 추천 뉴스
- JWT 인증
- 사용자 맞춤 뉴스 (선호 카테고리 기반)

---

## 8. 크롤링 대상

| 구분 | 언론사 | 비고 |
|------|--------|------|
| 국내 | 연합뉴스 | RSS 또는 HTML 파싱 |
| 국내 | 네이버 뉴스 | HTML 파싱 |
| 해외 | BBC | RSS 또는 HTML 파싱 |
| 해외 | Reuters | HTML 파싱 |

- 크롤링 주기: **1시간 간격** (`@Scheduled`)
- 서버 시작 시 초기 수집 실행
- 크롤링 실패 시 Mock 데이터로 자동 fallback

---

## 9. 실행 방법

```bash
# Backend
cd backend
./gradlew bootRun

# Frontend
cd frontend
npm install
npm run dev
```

- Backend 기본 포트: `8080`
- Frontend 개발 서버 포트: `5173` (Vite 기본값)
- CORS 설정으로 `localhost:5173` → `localhost:8080` 허용

---

## 10. 환경 설정

- `.env` 기본값 제공으로 별도 설정 없이 즉시 실행 가능
- H2 콘솔: `http://localhost:8080/h2-console` (개발 환경)
- 외부 의존성 최소화 (Zero Config 지향)
