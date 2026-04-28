package com.finantrack.backend.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.finantrack.backend.model.Transaction;
import com.finantrack.backend.model.TransactionType;

/**
 * Repository for Transaction entity with custom JPQL queries.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /** Returns all transactions belonging to a specific user. */
    List<Transaction> findByUserId(Long userId);

    /** Sums all amounts for a given user filtered by transaction type. */
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user.id = :userId AND t.type = :type")
    BigDecimal sumAmountByUserIdAndType(@Param("userId") Long userId, @Param("type") TransactionType type);

    /**
     * Returns spending grouped by category for EXPENSE transactions of a user.
     * Result: list of Object[] where [0] = category (String), [1] = total (BigDecimal)
     */
    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.type = 'EXPENSE' GROUP BY t.category")
    List<Object[]> findExpensesByCategory(@Param("userId") Long userId);
}