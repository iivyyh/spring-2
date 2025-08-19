package com.expense.project.domain;

import java.time.Instant;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "auditlogs")
public class AuditLog {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String actorUserId; // ko je izvršio akciju
  private String action;      // CREATE_TX, UPDATE_TX, DELETE_TX, CREATE_USER, UPDATE_USER, DELETE_USER
  private String entityId;    // id transakcije ili korisnika
  private Instant at = Instant.now();
  private String note;
  // getters/setters
}
