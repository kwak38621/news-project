# 📄 AI Prompt Specification – 뉴스 웹 서비스 개발

## 🧠 프로젝트 개요
뉴스를 한 눈에 확인할 수 있는 웹 애플리케이션을 개발한다.  
사용자는 다양한 카테고리의 뉴스를 빠르게 탐색하고, 직관적인 UI를 통해 주요 정보를 효율적으로 소비할 수 있어야 한다.

---

## 🏗️ 기술 스택

### Backend
- Spring Boot (Java)
- RESTful API 설계
- JWT 기반 인증 (선택)
- JPA / Hibernate 사용

### Frontend
- React (JavaScript)
- Axios 또는 Fetch API 사용
- 상태관리 (Context API 또는 Redux 선택 가능)
- 반응형 UI

### Server / Infra
- 서버 환경: 미정 (AWS, GCP, Vercel 등 선택 가능)
- CI/CD 적용 가능 구조

---

## 🎯 주요 기능

### 1. 뉴스 조회
- 최신 뉴스 리스트 제공
- 카테고리별 필터링 (정치, 경제, IT 등)
- 키워드 검색 기능

### 2. 뉴스 상세 보기
- 제목, 본문, 이미지 표시
- 출처 및 작성일 표시

### 3. UI/UX
- 직관적인 레이아웃
- 다크모드 지원 (선택)
- 로딩 상태 표시 (Skeleton UI 등)

### 4. 추가 기능 (선택)
- 북마크 기능
- 인기 뉴스 / 추천 뉴스
- 사용자 맞춤 뉴스 (선호 카테고리 기반)

---

## ⚙️ API 설계 가이드

- RESTful 규칙 준수
- JSON 형식 응답

### 예시 API
GET /api/news
GET /api/news/{id}
GET /api/news?category=IT

---

## 🚀 실행 및 권한 관련 조건

- 파일 접근 및 권한 요청 없이 즉시 실행 가능해야 함
- 최소한의 환경 설정 (Zero Config 지향)
- `.env` 기본값 제공
- 외부 API 실패 시 Mock 데이터 fallback 제공

---

## 📦 코드 생성 요구사항

- 실행 가능한 완성형 코드 제공
- 불필요한 설명 없이 핵심 코드 중심
- 전체 프로젝트 구조 포함

### 예시 구조
/backend
/frontend


- 프론트/백엔드 동시 실행 가능
- CORS 문제 해결 포함

---

## 🧩 개발 스타일 가이드

- 가독성 높은 코드 작성
- 필요한 곳에만 간결한 주석
- 컴포넌트 및 함수 단위 분리
- 예외 처리 포함 (try-catch, fallback UI 등)

---

## 🔥 추가 요청 사항 (중요)

- 사용자 입력 없이도 실행 가능해야 함
- 더미 데이터 또는 무료 뉴스 API 자동 연동
- 실행 명령어 포함

### 실행 방법
```bash
# backend
./gradlew bootRun

# frontend
npm install
npm start