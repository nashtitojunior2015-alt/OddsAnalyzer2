package com.oddsanalyzer.analysis;

import java.math.BigDecimal;

public record AnalysisResponse(
    BigDecimal rawHomeProbability,
    BigDecimal rawDrawProbability,
    BigDecimal rawAwayProbability,
    BigDecimal overround,
    BigDecimal fairHomeProbability,
    BigDecimal fairDrawProbability,
    BigDecimal fairAwayProbability,
    BigDecimal fairOddsForSelectedPrice,
    BigDecimal expectedValue,
    String interpretation
) {}
