package com.finantrack.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finantrack.backend.dto.request.TransactionRequest;
import com.finantrack.backend.dto.response.ApiResponse;
import com.finantrack.backend.dto.response.TransactionResponse;
import com.finantrack.backend.model.User;
import com.finantrack.backend.service.TransactionService;

import jakarta.validation.Valid;

/**
 * Controller for transaction CRUD endpoints.
 * All endpoints require a valid JWT — the authenticated user is resolved
 * via @AuthenticationPrincipal to enforce data isolation.
 */
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    // CONSTRUCTOR MANUAL
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /**
     * GET /transactions
     * Returns all transactions for the authenticated user.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getAll(
            @AuthenticationPrincipal User currentUser) {

        List<TransactionResponse> transactions = transactionService.getAllTransactions(currentUser);
        return ResponseEntity.ok(ApiResponse.ok(transactions));
    }

    /**
     * POST /transactions
     * Creates a new transaction linked to the authenticated user.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<TransactionResponse>> create(
            @Valid @RequestBody TransactionRequest request,
            @AuthenticationPrincipal User currentUser) {

        TransactionResponse response = transactionService.createTransaction(request, currentUser);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Transaction created", response));
    }

    /**
     * PUT /transactions/{id}
     * Updates an existing transaction. Returns 403 if not the owner.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TransactionResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody TransactionRequest request,
            @AuthenticationPrincipal User currentUser) {

        TransactionResponse response = transactionService.updateTransaction(id, request, currentUser);
        return ResponseEntity.ok(ApiResponse.ok("Transaction updated", response));
    }

    /**
     * DELETE /transactions/{id}
     * Deletes a transaction. Returns 403 if not the owner.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {

        transactionService.deleteTransaction(id, currentUser);
        return ResponseEntity.ok(ApiResponse.ok("Transaction deleted", null));
    }
}