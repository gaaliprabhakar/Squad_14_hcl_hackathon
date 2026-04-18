package com.payment.processor.controller;

import com.payment.processor.dto.MetricsResponse;
import com.payment.processor.service.MetricsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metrics")
public class MetricsController {

    private final MetricsService metricsService;

    public MetricsController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    /**
     * GET /api/metrics/summary
     */
    @GetMapping("/summary")
    public MetricsResponse getSummary() {
        return metricsService.getMetrics();
    }
}