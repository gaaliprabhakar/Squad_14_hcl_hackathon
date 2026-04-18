package com.payment.processor.controller;

import com.payment.processor.dto.ActivityResponse;
import com.payment.processor.dto.SummaryResponse;
import com.payment.processor.dto.AccountHistoryResponse;
import com.payment.processor.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    /**
     * GET /api/reports/summary
     */
    @GetMapping("/reports/summary")
    public SummaryResponse getSummary() {
        return reportService.getSummary();
    }

    /**
     * GET /api/reports/activity
     * Optional filters: status, accountId
     */
    @GetMapping("/reports/activity")
    public ActivityResponse getActivity(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String accountId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return reportService.getActivity(status, accountId, page, size);
    }
}