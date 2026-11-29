package com.oddsanalyzer.analysis;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import org.springframework.stereotype.Service;

@Service
public class OneXTwoAnalysisService {
    private static final MathContext MC = new MathContext(16, RoundingMode.HALF_UP);
    private static final BigDecimal ONE = BigDecimal.ONE;
    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public AnalysisResponse analyse(AnalysisRequest request) {
        BigDecimal qHome = ONE.divide(request.homeOdds(), MC);
        BigDecimal qDraw = ONE.divide(request.drawOdds(), MC);
        BigDecimal qAway = ONE.divide(request.awayOdds(), MC);
        BigDecimal total = qHome.add(qDraw).add(qAway, MC);
        if (total.compareTo(ZERO) <= 0) {
            throw new IllegalArgumentException("The odds do not produce valid implied probabilities.");
        }

        BigDecimal pHome = qHome.divide(total, MC);
        BigDecimal pDraw = qDraw.divide(total, MC);
        BigDecimal pAway = qAway.divide(total, MC);
        BigDecimal overround = total.subtract(ONE, MC);

        BigDecimal fairOdds = ONE.divide(request.modelProbability().max(new BigDecimal("0.00000001")), MC);
        BigDecimal ev = request.modelProbability().multiply(request.offeredOdds(), MC).subtract(ONE, MC);

        String interpretation = request.modelProbability().compareTo(ZERO) == 0
            ? "No positive model probability supplied; no value assessment."
            : ev.compareTo(ZERO) > 0
                ? "Positive model-based expected value estimate; not a guarantee."
                : "No positive model-based expected value at the supplied price.";

        return new AnalysisResponse(
            scale(qHome), scale(qDraw), scale(qAway), scale(overround),
            scale(pHome), scale(pDraw), scale(pAway),
            scale(fairOdds), scale(ev), interpretation
        );
    }

    private BigDecimal scale(BigDecimal value) {
        return value.setScale(6, RoundingMode.HALF_UP);
    }
}
