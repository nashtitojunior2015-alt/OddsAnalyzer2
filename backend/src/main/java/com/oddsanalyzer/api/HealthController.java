package com.oddsanalyzer.api;

import com.oddsanalyzer.provider.FootballOddsProvider;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HealthController {
    private final ObjectProvider<FootballOddsProvider> provider;
    public HealthController(ObjectProvider<FootballOddsProvider> provider) { this.provider = provider; }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Optional<FootballOddsProvider> configured = Optional.ofNullable(provider.getIfAvailable());
        return Map.of("status", "UP", "service", "odds-analyzer-api", "timestamp", Instant.now().toString(),
            "providerConfigured", configured.isPresent(), "provider", configured.map(FootballOddsProvider::providerCode).orElse("disabled"));
    }
}
