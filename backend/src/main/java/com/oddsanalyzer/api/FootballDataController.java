package com.oddsanalyzer.api;

import com.oddsanalyzer.provider.FootballOddsProvider;
import com.oddsanalyzer.provider.ProviderFixture;
import com.oddsanalyzer.provider.ProviderOddsQuote;
import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@ConditionalOnBean(FootballOddsProvider.class)
@RequestMapping("/api/v1")
public class FootballDataController {
    private final FootballOddsProvider provider;
    public FootballDataController(FootballOddsProvider provider) { this.provider = provider; }

    @GetMapping("/fixtures")
    public List<ProviderFixture> fixtures(@RequestParam(defaultValue = "") String date) {
        return provider.fetchFixtures(date.isBlank() ? LocalDate.now() : LocalDate.parse(date));
    }

    @GetMapping("/fixtures/{fixtureId}/odds")
    public List<ProviderOddsQuote> odds(@PathVariable String fixtureId) {
        if (!fixtureId.matches("[0-9]+")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid fixture ID");
        return provider.fetchPreMatchOneXTwoOdds(fixtureId);
    }
}
