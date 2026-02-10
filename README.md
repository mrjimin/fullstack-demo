
# 📦 Fullstack-demo

Spring Boot(Kotlin) + React 기반의 풀스택 웹 애플리케이션입니다.  
백엔드와 프론트엔드를 **하나의 Gradle 빌드로 통합**하여 관리합니다.

본 프로젝트는 학습 및 구조 실험을 목적으로 하며,  
풀스택 애플리케이션의 기본적인 구성과 빌드 방식을 정리하는 데 초점을 두었습니다.

---

## 기술 스택

### Backend
- Spring Boot 4.x
- Kotlin
- Gradle (Kotlin DSL)

<!--
- JPA (Hibernate)
- MySQL
-->

### Frontend
- React
- Vite
- npm

---

## 프로젝트 구조

```bash
.
├── frontend # 프론트엔드
│   ├── src
│   ├── package.json
│   └── vite.config.ts
├── src
│   └── main
│       ├── kotlin
│       └── resources
│           ├── static # 프론트엔드 빌드 결과물
│           └── application.properties
├── build.gradle.kts
└── README.md
```

---

## 프로젝트 목적
- Spring Boot(Kotlin) 기반 백엔드와 React 프론트엔드의 기본적인 통합 구조 정리
- Gradle을 통해 프론트엔드 빌드를 자동화하는 방식 학습

---

## 실행 환경

- Java 21
- Kotlin 2.3.0
- Node 24.13.0
- npm 11.6.2

[//]: # (- MySQL 8.x)

---

## 실행 방법

### 전체 빌드
```bash
./gradlew build
```
> `rootDir/out` 폴더에 실행 가능한 `jar` 파일이 생성됩니다.

### 백엔드 실행
```bash
./gradlew bootRun
# http://localhost:8080
```

### 프론트 엔드 개발 모드
```bash
cd frontend
npm install # 미 설치시
npm run dev
# http://localhost:5173/
```
> 이 경우 백엔드 서버는 별도 실행이 필요합니다.