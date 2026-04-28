package com.finantrack.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finantrack.backend.dto.response.ApiResponse;
import com.finantrack.backend.dto.response.ChartResponse;
import com.finantrack.backend.dto.response.SummaryResponse;
import com.finantrack.backend.model.User;
import com.finantrack.backend.service.DashboardService;

/**
 * Controller for dashboard aggregation endpoints.
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    // CONSTRUCTOR MANUAL
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    /**
     * GET /dashboard/summary
     * Returns totalBalance, totalIncome, totalExpense for the current user.
     */
    @GetMapping("/api/summary")
    public ResponseEntity<ApiResponse<SummaryResponse>> getSummary(
            @AuthenticationPrincipal User currentUser) {

        SummaryResponse summary = dashboardService.getSummary(currentUser);
        return ResponseEntity.ok(ApiResponse.ok(summary));
    }

    /**
     * GET /dashboard/charts
     * Returns expense totals grouped by category.
     */
    @GetMapping("/api/charts")
    public ResponseEntity<ApiResponse<ChartResponse>> getCharts(
            @AuthenticationPrincipal User currentUser) {

        ChartResponse charts = dashboardService.getCharts(currentUser);
        return ResponseEntity.ok(ApiResponse.ok(charts));
    }
}