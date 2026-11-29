package com.oddsanalyzer.analysis;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class OneXTwoAnalysisServiceTest {
    private final OneXTwoAnalysisService service = new OneXTwoAnalysisService();

    @Test
    void normalisesThreeOutcomesAndCalculatesPositiveEv() {
        var request = new AnalysisRequest(
            new BigDecimal("2.10"),
            new BigDecimal("3.40"),
            new BigDecimal("3.60"),
            new BigDecimal("2.10"),
            new BigDecimal("0.50")
        );

        var result = service.analyse(request);

        BigDecimal sum = result.fairHomeProbability()
            .add(result.fairDrawProbability())
            .add(result.fairAwayProbability());

        assertEquals(0, sum.subtract(BigDecimal.ONE).abs().compareTo(new BigDecimal("0.00001")));
        assertTrue(result.expectedValue().compareTo(BigDecimal.ZERO) > 0);
    }

    @Test
    void calculatesNegativeEvWhenModelProbabilityIsTooLow() {
        var request = new AnalysisRequest(
            new BigDecimal("2.00"),
            new BigDecimal("3.20"),
            new BigDecimal("4.00"),
            new BigDecimal("2.00"),
            new BigDecimal("0.40")
        );

        var result = service.analyse(request);
        assertTrue(result.expectedValue().compareTo(BigDecimal.ZERO) < 0);
    }
}
