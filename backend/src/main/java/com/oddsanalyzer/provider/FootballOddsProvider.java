package com.oddsanalyzer.provider;

import java.time.LocalDate;
import java.util.List;

/**
 * Provider boundary. Implementations map a real provider's response into
 * canonical internal records. Provider credentials belong in backend secrets.
 */
public interface FootballOddsProvider {
    String providerCode();

    List<ProviderFixture> fetchFixtures(LocalDate date);

    List<ProviderOddsQuote> fetchPreMatchOneXTwoOdds(String providerFixtureId);
}
