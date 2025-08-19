  package com.expense.project.domain;


  import jakarta.persistence.*;
  import lombok.Getter;
  import lombok.Setter;

  @Entity
  @Setter
  @Getter
  @Table(name = "categories")
  public class Category {
    @Id
    private String id; // "1","2",...
    @Column(nullable=false, unique=true) private String name;
    // getters/setters
  }