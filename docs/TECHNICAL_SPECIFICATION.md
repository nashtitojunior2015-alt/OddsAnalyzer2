# Technical Specification — Odds Analyzer

## 1. Product decisions
| Decision | Release 1 |
|---|---|
| Coverage | Global, subject to provider coverage |
| Sport | Association football |
| Market | 1X2 only |
| Odds collection | Automatic pre-match |
| Clients | Android + responsive web |
| Budget | Low-cost-first |
| Live odds | Excluded |
| Betting execution | Excluded; analysis and paper tracking only |

## 2. System boundaries
The backend is the system of record. Android and web are clients and must not call the bookmaker data provider directly. Provider credentials must never be shipped in client code.

### Logical flow
1. Scheduler requests fixtures and pre-match 1X2 odds from the provider.
2. Provider adapter maps provider-specific responses into canonical internal models.
3. Validation rejects malformed prices, unknown fixtures, duplicate snapshots and stale data.
4. PostgreSQL stores fixtures, bookmaker identities and timestamped odds snapshots.
5. Analysis service calculates market-implied probabilities, removes overround, compares available prices and evaluates a separately supplied model probability when one exists.
6. REST API serves fixture, odds and analysis data to both clients.
7. A later notification worker sends alerts for qualifying opportunities.

## 3. Provider strategy
Use a provider adapter interface so the selected vendor can be replaced without changing clients or analysis logic.

Provider acceptance test:
- Competition coverage across requested regions, including Africa.
- Pre-match 1X2 odds availability by fixture.
- Bookmaker coverage relevant to intended users.
- Odds update frequency and timestamps.
- Historical odds availability and retention.
- Request quotas, pricing and overage rules.
- Commercial use, caching and redistribution terms.
- Stable identifiers for fixtures, teams, leagues and bookmakers.

Do not claim universal coverage. Store provider coverage metadata and expose missing coverage to administrators.

## 4. Canonical 1X2 market model
Each fixture has exactly three outcomes:
- HOME
- DRAW
- AWAY

Decimal odds must be finite and greater than 1.0. Suspended, missing, zero, negative or malformed odds are not analysable.

For odds O_H, O_D and O_A:
q_i = 1 / O_i
overround = q_H + q_D + q_A - 1
p_i = q_i / (q_H + q_D + q_A)

The p_i values are normalised market-implied probabilities. They are not independent forecasts.

Expected value for offered decimal odds O and an independent model probability p:
EV = p * O - 1

Do not calculate or publish an independent EV when no independent model probability exists. In that case show market fair odds / price comparison only.

Fractional Kelly may be added after model validation:
b = O - 1
f* = (b*p - (1-p)) / b
stake = bankroll * max(0, f*) * configured_fraction
Apply a user-defined maximum stake and exposure cap. This is a mathematical estimate, not financial advice or a guarantee.

## 5. Data quality rules
- Persist source and `observed_at` timestamp for every price.
- Mark a quote stale after a configurable age threshold.
- Do not merge prices from different fixtures or market periods.
- Preserve bookmaker identity and outcome mapping.
- Ignore suspended markets.
- Do not silently substitute missing odds.
- Record provider errors, quota responses and ingestion run status.
- Avoid duplicate snapshots using provider IDs and/or deterministic uniqueness keys.

## 6. Core database entities
- users
- leagues
- teams
- fixtures
- bookmakers
- markets
- odds_snapshots
- analysis_runs
- analyses
- selections
- match_results
- bankroll_settings
- notification_preferences
- provider_runs

The initial SQL migration establishes the main reference and odds-history tables. Additional migrations are required as features are implemented.

## 7. REST API conventions
Base path: `/api/v1`

Initial endpoints:
- `GET /health`
- `POST /analysis/1x2`

Planned endpoints:
- `GET /fixtures?from=&to=&leagueId=`
- `GET /fixtures/{fixtureId}`
- `GET /fixtures/{fixtureId}/odds`
- `GET /fixtures/{fixtureId}/odds/history`
- `GET /analyses?date=&leagueId=&minEdge=`
- `GET /analyses/{analysisId}`
- `POST /selections`
- `GET /performance`
- `GET/PUT /bankroll`
- `GET /admin/provider-health`

Use ISO-8601 timestamps in UTC. Use decimal values for odds and probabilities. Add pagination and consistent error responses before production.

## 8. Security and privacy
- Backend-only provider credentials.
- HTTPS in production.
- Password hashing using a modern adaptive password hash when authentication is implemented.
- Role-based authorisation for administration.
- Per-user ownership checks for bankrolls, selections and preferences.
- Rate limiting and request validation.
- Secrets stored in GitHub Actions secrets or deployment secret manager.
- Backups and tested restore process.
- Audit logs for privileged changes.

## 9. Non-functional requirements
- Android and web must display the same backend analysis record.
- All analysis records must retain source timestamps and calculation version.
- Provider outages must not crash the API.
- Jobs must be retry-safe and idempotent.
- Monitoring must show last successful provider update and stale-data count.
- The system must distinguish no data from no qualifying opportunity.

## 10. Release gates
No public recommendation feed until:
1. Provider coverage is tested.
2. Odds mapping is verified for home/draw/away.
3. Probability calculations pass automated tests.
4. Stale and suspended prices are filtered.
5. Independent model probabilities are validated before EV labels are enabled.
6. Historical backtesting and paper tracking are available.
