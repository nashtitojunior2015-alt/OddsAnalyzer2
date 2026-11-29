package com.oddsanalyzer.analysis;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record AnalysisRequest(
    @NotNull @DecimalMin("1.01") BigDecimal homeOdds,
    @NotNull @DecimalMin("1.01") BigDecimal drawOdds,
    @NotNull @DecimalMin("1.01") BigDecimal awayOdds,
    @NotNull @DecimalMin("1.01") BigDecimal offeredOdds,
    @NotNull @DecimalMin("0.0") @DecimalMax("1.0") BigDecimal modelProbability
) {}
