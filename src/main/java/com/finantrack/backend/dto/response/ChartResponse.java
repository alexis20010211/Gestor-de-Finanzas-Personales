package com.finantrack.backend.dto.response;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Response DTO for /dashboard/charts endpoint.
 * Contains expense amounts grouped by category.
 */
public class ChartResponse {

    /** Key: category name, Value: total expense amount for that category. */
    private Map<String, BigDecimal> expensesByCategory;

    // Constructor vacío
    public ChartResponse() {}

    // Constructor completo
    public ChartResponse(Map<String, BigDecimal> expensesByCategory) {
        this.expensesByCategory = expensesByCategory;
    }

    // Getter
    public Map<String, BigDecimal> getExpensesByCategory() {
        return expensesByCategory;
    }

    // Setter
    public void setExpensesByCategory(Map<String, BigDecimal> expensesByCategory) {
        this.expensesByCategory = expensesByCategory;
    }
}