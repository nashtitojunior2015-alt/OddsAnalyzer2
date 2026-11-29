# Odds Analyzer — Rebuild Starter

A clean monorepo starter for an automatic **pre-match football 1X2 odds analysis** platform with Android and web clients sharing one backend.

## Locked product scope
- Global football coverage, limited to competitions actually supplied by the selected provider.
- 1X2 only: home, draw, away.
- Pre-match odds only; no in-play collection in release 1.
- Low-cost-first deployment.
- Android and web clients use the same REST API.
- No guaranteed-winner claims. All outputs are estimates and may be wrong.

## Repository layout
- `backend/` — Java 21 / Spring Boot API and analysis engine.
- `android/` — Kotlin / Jetpack Compose Android starter.
- `web/` — Next.js web starter.
- `database/` — PostgreSQL schema.
- `.github/workflows/` — independent CI workflows.
- `docs/` — architecture, calculations, setup and implementation plan.

## What works in this starter
- Backend health endpoint: `GET /api/v1/health`
- 1X2 analysis endpoint: `POST /api/v1/analysis/1x2`
- Unit tests for probability normalisation and expected value.
- Android and web shell projects.
- PostgreSQL schema and local Docker Compose configuration.

## What is intentionally not live yet
No bookmaker API key or provider is bundled. The odds-provider adapter is a defined integration boundary, not a claim that live odds are already being collected. Provider selection must follow a coverage test for global leagues, bookmakers, update frequency, terms and cost.

## Requirements
- Java 21
- Gradle 8.14+ for backend
- Android Studio with JDK 17 and Android SDK
- Node.js 22+
- Docker Desktop (optional, for local PostgreSQL)

## Start the backend
```bash
cd backend
gradle bootRun
```
Backend health:
`http://localhost:8080/api/v1/health`

## Run backend tests
```bash
cd backend
gradle test
```

## Start the web shell
```bash
cd web
npm install
npm run dev
```
Open `http://localhost:3000`.

Set `NEXT_PUBLIC_API_BASE_URL` to the backend URL if needed. For a browser on another device, use the computer's LAN IP or deployed HTTPS API address, not `localhost`.

## Android
Open the `android/` folder in Android Studio and allow Gradle sync. The initial screen is a UI shell; API integration is a later implementation step. The Android CI workflow builds the debug APK using an installed Gradle distribution.

## Local PostgreSQL
From the repository root:
```bash
docker compose up -d
```
Database defaults are for local development only. Change credentials before any shared or production deployment.

## API example
```bash
curl -X POST http://localhost:8080/api/v1/analysis/1x2 \
  -H "Content-Type: application/json" \
  -d '{
    "homeOdds": 2.10,
    "drawOdds": 3.40,
    "awayOdds": 3.60,
    "offeredOdds": 2.10,
    "modelProbability": 0.50
  }'
```
This endpoint calculates the no-vig market probabilities and the expected value for a supplied model probability. In this starter, the model probability is caller-supplied for testing; it is **not** an independently trained prediction model.

## Security
- Never commit API keys, passwords, signing keys or production database credentials.
- Provider secrets belong in backend environment variables / secret manager.
- Use HTTPS in production.
- Add authentication and authorisation before exposing private user data or administration endpoints.
- The starter analysis endpoint is public and is intended for development only.

## Current implementation status
This is the first project foundation, not a finished betting product. Automatic provider ingestion, persistence services, user accounts, notifications, result settlement, backtesting and production deployment remain planned implementation work. See `docs/IMPLEMENTATION_PLAN.md`.
