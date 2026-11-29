# Implementation Plan

## Phase 0 — Foundation (this starter)
- [x] Monorepo folders and documentation.
- [x] Spring Boot API shell.
- [x] Health endpoint.
- [x] Testable 1X2 market calculation endpoint.
- [x] PostgreSQL initial schema.
- [x] Android Compose shell.
- [x] Next.js web shell.
- [x] Separate GitHub Actions workflows.

## Phase 1 — Provider selection and coverage proof
- Compare candidate provider plans against required global competitions.
- Test African and European league coverage, bookmaker coverage and update frequency.
- Confirm legal/commercial terms and quotas.
- Build provider adapter and scheduled pre-match ingestion.
- Persist fixtures, bookmakers and timestamped odds.
- Add ingestion run monitoring and retry/backoff.

Exit criteria: a daily automated job stores real provider-sourced fixtures and all three 1X2 outcomes where available, with source timestamps.

## Phase 2 — Data and analysis services
- Implement canonical fixture and odds repositories.
- Add best-price comparison across bookmakers.
- Add overround and no-vig market probability calculations.
- Add stale-price and suspended-market controls.
- Add independent prediction model only after sourcing suitable historical data.
- Version all model calculations.
- Build automated unit and integration tests.

Exit criteria: every displayed price is traceable to a provider, bookmaker, fixture and timestamp.

## Phase 3 — Android
- Add API client and environment-specific base URL.
- Implement dashboard, fixtures, match detail, odds comparison and analysis screens.
- Add filters and refresh states.
- Add offline/error states and data freshness labels.
- Add push notifications after authentication and alert preferences exist.

Exit criteria: Android displays live backend data and handles provider/backend outages gracefully.

## Phase 4 — Web
- Add server-side API integration.
- Implement dashboard, fixture search, odds table, analysis detail and admin provider health.
- Add responsive layout and accessible tables.
- Add authentication before personal data is introduced.

Exit criteria: web and Android display the same canonical analysis records.

## Phase 5 — Performance and paper tracking
- Record selections and closing prices.
- Import final results.
- Settle paper selections.
- Report ROI/yield, calibration, Brier score and closing-line value where data permits.
- Avoid using raw hit rate alone as a measure of model quality.

Exit criteria: reports are reproducible from stored odds, selections and results.

## Phase 6 — Production hardening
- Authentication, roles, rate limits and audit trail.
- HTTPS, backups and restore drills.
- Monitoring and alerting.
- Provider quota controls and budget alerts.
- Android release signing and secure key handling.
- Deployment and rollback documentation.

## Low-budget operating strategy
- Begin with one provider and one data feed.
- Poll only upcoming fixtures and only as frequently as the provider quota permits.
- Cache provider responses and deduplicate snapshots.
- Start with one backend instance and managed PostgreSQL or a small PostgreSQL host.
- Avoid Redis, message brokers and microservices until actual workload requires them.
- Keep live odds, premium historical data and additional markets out of release 1.
