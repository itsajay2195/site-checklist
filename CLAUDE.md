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
- Done: `POST /api/auth/register` (`com.sitecheck.auth`), branch `feat/auth`, with a rollback test.
- Done: JWT security and company scoping (`/api/users`), `TokenService`; open company endpoints removed. Branch `feat/login`.
- Done: login endpoint (`POST /api/auth/login`), written by the developer, on `feat/login`. No test for it yet.
- Done: checklist templates (Flyway V2, V3: 21 standard lists) and `GET /api/templates` (`com.sitecheck.template`), branch `feat/templates`. No test for the endpoint yet.
- Done: projects (`com.sitecheck.project`, Flyway V4): copied checklists, show/hide a list, item status with remarks and history, integration tests. Branch `feat/projects`. Each list is once per project; per-floor copies to be decided after the first demo (`floor_number` is ready).
- Done: setup key (`SETUP_KEY`) on register, and `backend/Dockerfile` (branch `feat/deploy`).
- Done: backend live on Railway (`https://site-checklist-production.up.railway.app`, Root Directory `backend`). Move app and database to Singapore.
- Next: Expo app in `mobile/`, starting with login. Demo uses a dummy company; clear the database before real data.
- Reminder: after the release work, walk the developer through `com.sitecheck.project` (written by Claude; they asked to be reminded).
- Open: whether to rename package `com.sitecheck` to `com.civilchecklist`.

## Run the backend
    docker compose up -d
    cd backend
    export JAVA_HOME="$(brew --prefix openjdk@21)/libexec/openjdk.jdk/Contents/Home"
    ./mvnw spring-boot:run

## Notes
- After each step, update `docs/interview-notes.html` (mark built vs designed).

## Version 1 (decided 2026-12-31)
- Android only. Offline sync is the only thing deferred; the app is online-only in v1.
- All lists from the friend's checklist document are loaded; per-project on/off per list (hide, never delete). Design & Drawing lists on by default; team tests those first.
- In scope: item status (Pending/In Progress/Pass/Fail/N/A), remarks, history, floors, sequential mode, progress, photo/document upload, assignee and reviewer approval, rectification owner and date, drawing revisions, PDF reports, dashboard, notifications, map.
