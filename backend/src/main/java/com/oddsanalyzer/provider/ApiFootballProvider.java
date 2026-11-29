package com.oddsanalyzer.provider;

import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** API-Football adapter. The API key is read from backend configuration, never from the app. */
@Component
@ConditionalOnExpression("!'${odds.api-key:}'.isEmpty()")
public class ApiFootballProvider implements FootballOddsProvider {
    private final RestClient client;

    public ApiFootballProvider(@Value("${odds.api-key}") String apiKey) {
        this.client = RestClient.builder()
            .baseUrl("https://v3.football.api-sports.io")
            .defaultHeader("x-apisports-key", apiKey)
            .build();
    }

    @Override public String providerCode() { return "api-football"; }

    @Override
    public List<ProviderFixture> fetchFixtures(LocalDate date) {
        JsonNode root = client.get().uri(uri -> uri.path("/fixtures").queryParam("date", date).build())
            .retrieve().body(JsonNode.class);
        List<ProviderFixture> fixtures = new ArrayList<>();
        JsonNode rows = root == null ? null : root.path("response");
        if (rows == null || !rows.isArray()) return fixtures;
        for (JsonNode row : rows) {
            JsonNode fixture = row.path("fixture");
            JsonNode league = row.path("league");
            JsonNode teams = row.path("teams");
            fixtures.add(new ProviderFixture(
                fixture.path("id").asText(), league.path("id").asText(), league.path("name").asText(),
                teams.path("home").path("id").asText(), teams.path("home").path("name").asText(),
                teams.path("away").path("id").asText(), teams.path("away").path("name").asText(),
                Instant.parse(fixture.path("date").asText())
            ));
        }
        return fixtures;
    }

    @Override
    public List<ProviderOddsQuote> fetchPreMatchOneXTwoOdds(String providerFixtureId) {
        JsonNode root = client.get().uri(uri -> uri.path("/odds").queryParam("fixture", providerFixtureId).build())
            .retrieve().body(JsonNode.class);
        List<ProviderOddsQuote> quotes = new ArrayList<>();
        JsonNode responses = root == null ? null : root.path("response");
        if (responses == null || !responses.isArray()) return quotes;
        for (JsonNode response : responses) {
            for (JsonNode bookmaker : response.path("bookmakers")) {
                for (JsonNode bet : bookmaker.path("bets")) {
                    String market = bet.path("name").asText("").toLowerCase();
                    if (!(market.contains("match winner") || market.equals("1x2") || market.contains("fulltime result"))) continue;
                    BigDecimal home = null, draw = null, away = null;
                    for (JsonNode value : bet.path("values")) {
                        String label = value.path("value").asText("").toLowerCase();
                        BigDecimal odd = decimal(value.path("odd").asText());
                        if (label.equals("home") || label.equals("1")) home = odd;
                        else if (label.equals("draw") || label.equals("x")) draw = odd;
                        else if (label.equals("away") || label.equals("2")) away = odd;
                    }
                    if (home != null && draw != null && away != null) {
                        quotes.add(new ProviderOddsQuote(providerFixtureId, bookmaker.path("id").asText(),
                            bookmaker.path("name").asText(), home, draw, away, Instant.now(), false));
                    }
                }
            }
        }
        return quotes;
    }

    private BigDecimal decimal(String value) {
        try { return new BigDecimal(value); } catch (RuntimeException ex) { return null; }
    }
}
