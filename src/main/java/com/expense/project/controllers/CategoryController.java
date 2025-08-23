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
import com.expense.project.dto.CategoryDto;
import com.expense.project.dto.TransactionCreateDto;
import com.expense.project.dto.TransactionDto;
import com.expense.project.repo.CategoryRepository;
import com.expense.project.service.TransactionService;

import jakarta.validation.Valid;

@RestController @RequestMapping("/api/categories")
public class CategoryController {
  private final CategoryRepository repo;
  public CategoryController(CategoryRepository repo){ this.repo=repo; }

  @GetMapping
  public List<CategoryDto> all(){
    return repo.findAll().stream().map(c-> new CategoryDto(c.getId(), c.getName())).toList();
  }
}
