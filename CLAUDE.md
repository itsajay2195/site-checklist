# Civil checklist app

Mobile app for a civil engineer to track construction checklists across projects. Also a learning project: the developer is new to Java and Spring Boot and wants to explain this work in job interviews.

## How to work
- Explain Java/Spring concepts while building. Small steps, one layer at a time.
- From the first CRUD API onward, the developer writes some code and Claude reviews it.

## Requirements
- Projects have a location (lat/lng), shown as markers on an in-app map and in a side drawer.
- Each project has per-floor checklists and a site-level checklist.
- Items can nest to any depth. Admin can add, edit and delete checklists and items.
- Sequential mode is optional. When on, show the next item and notify. ETAs may come later.
- Progress and finished/unfinished views.
- Remarks and attachments per item.
- Company accounts with an individual login per user; roles ADMIN and MEMBER. Anyone in the company can tick.
- No dependencies between floors yet (may be added later).

## Stack
- Mobile: Expo (React Native, TypeScript), expo-sqlite with Drizzle (not Realm), react-native-maps.
- Backend: Java 21, Spring Boot 4.1, Spring Security (JWT), Spring Data JPA, PostgreSQL, Flyway, Testcontainers.

## Architecture
- Templates are copied, not referenced: company default -> project template -> floor checklists. Template changes must keep ticked items.
- `parent_id` + `position` for the item tree. Only items without children are ticked; a parent completes when its children do. Only the most recently ticked item can be unticked (sequential mode). The server enforces the rules.
- Local SQLite is the only source for screens. Ticks, remarks and photos are local first (row + outbox entry). Project and checklist setup is online only and server first, then pulled.
- Sync pushes then pulls. Per-company change version, client-generated UUIDs, idempotent operations, soft deletes (`updated_at`, `deleted_at`). First tick to reach the server wins. Remarks are a list of comments.
- Files go in object storage (S3/MinIO); the database holds the key.

## Status
- Done: backend skeleton and `/api/health` in `backend/`.
- Done: PostgreSQL via `compose.yaml` (port 5433), Flyway V1 (`company`, `users`), Testcontainers test. Tests need Docker running.
- Done: company create/list API (`com.sitecheck.company`), with web layer tests. Merged to `main`.
- Done: user add/list API with BCrypt (`com.sitecheck.user`), branch `feat/user-api`, with web layer tests.
- Next: register company + first admin, JWT login, company scoping.
- Open: whether to rename package `com.sitecheck` to `com.civilchecklist`.

## Run the backend
    docker compose up -d
    cd backend
    export JAVA_HOME="$(brew --prefix openjdk@21)/libexec/openjdk.jdk/Contents/Home"
    ./mvnw spring-boot:run

## Notes
- After each step, update `docs/interview-notes.html` (mark built vs designed).
