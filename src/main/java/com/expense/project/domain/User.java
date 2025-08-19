package com.expense.project.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;


@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
  @Id
  private String id; // UUID string – lakše mapiranje na stari FE id
  @Column(nullable = false, unique = true)
  private String email;
  @Column(nullable = false)
  private String name;
  @Column(nullable = false)
  private String password; // BCrypt
  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"), uniqueConstraints = @UniqueConstraint(columnNames = {
      "user_id", "role_id" }))
  private Set<Role> roles = new HashSet<>();

  private Instant createdAt = Instant.now();
  // getters/setters
}
