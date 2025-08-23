package com.expense.project.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.expense.project.domain.Transaction;
import com.expense.project.dto.TransactionCreateDto;
import com.expense.project.dto.TransactionDto;
import com.expense.project.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService tx;

    public TransactionController(TransactionService tx) {
        this.tx = tx;
    }

    @GetMapping
    public List<TransactionDto> list(@RequestParam String accountId) {
        return tx.listByAccount(accountId).stream()
                .map(t -> new TransactionDto(t.getId(), t.getText(), t.getAmount(), t.getCategoryId(), t.getAccountId(),
                        t.getCreatedAt()))
                .toList();
    }

    @PostMapping
    public ResponseEntity<TransactionDto> create(@Valid @RequestBody TransactionCreateDto dto, Authentication auth) {
        // actorId = current user id (we fetch by email via repo if treba) – zbog
        // jednostavnosti prosleđujemo accountId iz dto
        Transaction saved = tx.create(dto, dto.getAccountId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new TransactionDto(saved.getId(), saved.getText(), saved.getAmount(), saved.getCategoryId(),
                        saved.getAccountId(), saved.getCreatedAt()));
    }

    @PutMapping("/{id}")
    public TransactionDto update(@PathVariable String id, @Valid @RequestBody TransactionCreateDto dto,
            Authentication auth) {
        Transaction saved = tx.update(id, dto, dto.getAccountId());
        return new TransactionDto(saved.getId(), saved.getText(), saved.getAmount(), saved.getCategoryId(),
                saved.getAccountId(), saved.getCreatedAt());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id, Authentication auth) {
        // actorId = iz tokena; za jednostavnost koristimo "sub" – preskačemo lookup
        tx.delete(id, "actor");
    }
}
