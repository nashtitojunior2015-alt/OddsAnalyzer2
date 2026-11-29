package com.oddsanalyzer.provider;

import java.time.Instant;

public record ProviderFixture(
    String providerFixtureId,
    String leagueProviderId,
    String leagueName,
    String homeTeamProviderId,
    String homeTeamName,
    String awayTeamProviderId,
    String awayTeamName,
    Instant kickoffAt
) {}
