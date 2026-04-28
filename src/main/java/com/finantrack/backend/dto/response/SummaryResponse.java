package com.finantrack.backend.dto.response;

import java.math.BigDecimal;

/**
 * Response DTO for /dashboard/summary endpoint.
 */
public class SummaryResponse {

    private BigDecimal totalBalance;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;

    // Constructor vacío
    public SummaryResponse() {}

    // Constructor completo
    public SummaryResponse(BigDecimal totalBalance,
                           BigDecimal totalIncome,
                           BigDecimal totalExpense) {
        this.totalBalance = totalBalance;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
    }

    // Getters
    public BigDecimal getTotalBalance() {
        return totalBalance;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    // Setters
    public void setTotalBalance(BigDecimal totalBalance) {
        this.totalBalance = totalBalance;
    }

    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public void setTotalExpense(BigDecimal totalExpense) {
        this.totalExpense = totalExpense;
    }
}