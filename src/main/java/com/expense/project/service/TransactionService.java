package com.expense.project.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.expense.project.domain.AuditLog;
import com.expense.project.domain.Transaction;
import com.expense.project.dto.TransactionCreateDto;
import com.expense.project.repo.AuditLogRepository;
import com.expense.project.repo.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {
    private final TransactionRepository txRepo;
    private final AuditLogRepository audit;

    public TransactionService(TransactionRepository txRepo, AuditLogRepository audit) {
        this.txRepo = txRepo;
        this.audit = audit;
    }

    public List<Transaction> listByAccount(String accountId) {
        return txRepo.findByAccountIdOrderByCreatedAtDesc(accountId);
    }

    @Transactional
    public Transaction create(TransactionCreateDto dto, String actorId) {
        Transaction t = new Transaction();
        t.setId(UUID.randomUUID().toString());
        t.setText(dto.getText());
        t.setAmount(dto.getAmount());
        t.setCategoryId(dto.getCategoryId());
        t.setAccountId(dto.getAccountId());
        Transaction saved = txRepo.save(t);
        log(actorId, "CREATE_TX", saved.getId(), "Create transaction");
        return saved;
    }

    @Transactional
    public Transaction update(String id, TransactionCreateDto dto, String actorId) {
        Transaction t = txRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        t.setText(dto.getText());
        t.setAmount(dto.getAmount());
        t.setCategoryId(dto.getCategoryId());
        t.setAccountId(dto.getAccountId());
        Transaction saved = txRepo.save(t);
        log(actorId, "UPDATE_TX", id, "Update transaction");
        return saved;
    }

    @Transactional
    public void delete(String id, String actorId) {
        if (!txRepo.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        txRepo.deleteById(id);
        log(actorId, "DELETE_TX", id, "Delete transaction");
    }

    private void log(String actorId, String action, String entityId, String note) {
        AuditLog a = new AuditLog();
        a.setActorUserId(actorId);
        a.setAction(action);
        a.setEntityId(entityId);
        a.setNote(note);
        audit.save(a);
    }
}
