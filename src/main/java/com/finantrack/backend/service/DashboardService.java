package com.finantrack.backend.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finantrack.backend.dto.response.ChartResponse;
import com.finantrack.backend.dto.response.SummaryResponse;
import com.finantrack.backend.model.TransactionType;
import com.finantrack.backend.model.User;
import com.finantrack.backend.repository.TransactionRepository;

/**
 * Service that aggregates financial data for dashboard endpoints.
 */
@Service
public class DashboardService {

    private final TransactionRepository transactionRepository;

    // Constructor manual
    public DashboardService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional(readOnly = true)
    public SummaryResponse getSummary(User currentUser) {
        Long userId = currentUser.getId();

        BigDecimal totalIncome = transactionRepository
                .sumAmountByUserIdAndType(userId, TransactionType.INCOME);

        BigDecimal totalExpense = transactionRepository
                .sumAmountByUserIdAndType(userId, TransactionType.EXPENSE);

        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        if (totalExpense == null) totalExpense = BigDecimal.ZERO;

        BigDecimal balance = totalIncome.subtract(totalExpense);

        //  sin builder()
        return new SummaryResponse(
                balance,
                totalIncome,
                totalExpense
        );
    }

    @Transactional(readOnly = true)
    public ChartResponse getCharts(User currentUser) {
        List<Object[]> rows =
                transactionRepository.findExpensesByCategory(currentUser.getId());

        Map<String, BigDecimal> expensesByCategory = new LinkedHashMap<>();

        for (Object[] row : rows) {
            String category = (String) row[0];
            BigDecimal total = (BigDecimal) row[1];
            expensesByCategory.put(category, total);
        }

        //  sin builder()
        return new ChartResponse(expensesByCategory);
    }
}