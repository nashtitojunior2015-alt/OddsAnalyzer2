CREATE TABLE leagues (
    id BIGSERIAL PRIMARY KEY,
    provider_code VARCHAR(100),
    name VARCHAR(200) NOT NULL,
    country_code VARCHAR(8),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    UNIQUE (provider_code)
);

CREATE TABLE teams (
    id BIGSERIAL PRIMARY KEY,
    provider_code VARCHAR(100),
    name VARCHAR(200) NOT NULL,
    country_code VARCHAR(8),
    UNIQUE (provider_code)
);

CREATE TABLE fixtures (
    id BIGSERIAL PRIMARY KEY,
    provider_code VARCHAR(120) NOT NULL UNIQUE,
    league_id BIGINT REFERENCES leagues(id),
    home_team_id BIGINT REFERENCES teams(id),
    away_team_id BIGINT REFERENCES teams(id),
    kickoff_at TIMESTAMPTZ NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'SCHEDULED',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE bookmakers (
    id BIGSERIAL PRIMARY KEY,
    provider_code VARCHAR(120) UNIQUE,
    name VARCHAR(200) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE odds_snapshots (
    id BIGSERIAL PRIMARY KEY,
    fixture_id BIGINT NOT NULL REFERENCES fixtures(id),
    bookmaker_id BIGINT NOT NULL REFERENCES bookmakers(id),
    market_code VARCHAR(16) NOT NULL CHECK (market_code = '1X2'),
    home_odds NUMERIC(10,4),
    draw_odds NUMERIC(10,4),
    away_odds NUMERIC(10,4),
    observed_at TIMESTAMPTZ NOT NULL,
    source VARCHAR(80) NOT NULL,
    suspended BOOLEAN NOT NULL DEFAULT FALSE,
    CHECK (home_odds IS NULL OR home_odds > 1),
    CHECK (draw_odds IS NULL OR draw_odds > 1),
    CHECK (away_odds IS NULL OR away_odds > 1)
);

CREATE INDEX idx_fixtures_kickoff ON fixtures(kickoff_at);
CREATE INDEX idx_odds_fixture_observed ON odds_snapshots(fixture_id, observed_at DESC);
CREATE INDEX idx_odds_bookmaker_observed ON odds_snapshots(bookmaker_id, observed_at DESC);

CREATE TABLE provider_runs (
    id BIGSERIAL PRIMARY KEY,
    provider_code VARCHAR(80) NOT NULL,
    started_at TIMESTAMPTZ NOT NULL,
    finished_at TIMESTAMPTZ,
    status VARCHAR(24) NOT NULL,
    records_received INTEGER NOT NULL DEFAULT 0,
    records_saved INTEGER NOT NULL DEFAULT 0,
    error_message TEXT
);
