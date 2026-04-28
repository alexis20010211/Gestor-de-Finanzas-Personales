package com.finantrack.backend.service;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.finantrack.backend.dto.request.TransactionRequest;
import com.finantrack.backend.dto.response.TransactionResponse;
import com.finantrack.backend.exception.AccessDeniedException;
import com.finantrack.backend.exception.ResourceNotFoundException;
import com.finantrack.backend.model.Transaction;
import com.finantrack.backend.model.User;
import com.finantrack.backend.repository.TransactionRepository;

/**
 * Service for all CRUD operations on Transaction entities.
 * Enforces ownership — users can only read/modify their own transactions.
 */
@Service
public class TransactionService {

    private static final Logger log = Logger.getLogger(TransactionService.class.getName());

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> getAllTransactions(User currentUser) {
        return transactionRepository.findByUserId(currentUser.getId())
                .stream()
                .map(TransactionResponse::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public TransactionResponse createTransaction(TransactionRequest request, User currentUser) {

        //  SIN builder()
        Transaction transaction = new Transaction();
        transaction.setUser(currentUser);
        transaction.setType(request.getType());
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setDescription(request.getDescription());
        transaction.setDate(request.getDate());

        Transaction saved = transactionRepository.save(transaction);

        log.info("Transaction created [id=" + saved.getId() +
                "] for user [" + currentUser.getEmail() + "]");

        return TransactionResponse.from(saved);
    }

    @Transactional
    public TransactionResponse updateTransaction(Long id,
                                                TransactionRequest request,
                                                User currentUser) {

        Transaction transaction = findAndVerifyOwnership(id, currentUser);

        transaction.setType(request.getType());
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setDescription(request.getDescription());
        transaction.setDate(request.getDate());

        Transaction updated = transactionRepository.save(transaction);

        log.info("Transaction updated [id=" + id +
                "] by user [" + currentUser.getEmail() + "]");

        return TransactionResponse.from(updated);
    }

    @Transactional
    public void deleteTransaction(Long id, User currentUser) {
        findAndVerifyOwnership(id, currentUser);
        transactionRepository.deleteById(id);

        log.info("Transaction deleted [id=" + id +
                "] by user [" + currentUser.getEmail() + "]");
    }

    private Transaction findAndVerifyOwnership(Long id, User currentUser) {

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found with id: " + id)
                );

        if (!transaction.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException();
        }

        return transaction;
    }
}