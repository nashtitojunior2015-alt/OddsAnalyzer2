package com.oddsanalyzer.analysis;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/analysis")
public class OneXTwoAnalysisController {
    private final OneXTwoAnalysisService service;

    public OneXTwoAnalysisController(OneXTwoAnalysisService service) {
        this.service = service;
    }

    @PostMapping("/1x2")
    public AnalysisResponse analyse(@Valid @RequestBody AnalysisRequest request) {
        return service.analyse(request);
    }
}
