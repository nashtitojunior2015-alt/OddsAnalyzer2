package com.oddsanalyzer.provider;

import java.math.BigDecimal;
import java.time.Instant;

public record ProviderOddsQuote(
    String providerFixtureId,
    String bookmakerProviderId,
    String bookmakerName,
    BigDecimal homeOdds,
    BigDecimal drawOdds,
    BigDecimal awayOdds,
    Instant observedAt,
    boolean suspended
) {}
