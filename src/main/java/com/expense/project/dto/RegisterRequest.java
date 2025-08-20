package com.expense.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterRequest {
  @NotBlank
  private String email;
  @NotBlank
  private String name;
  @NotBlank
  private String password;
  private String role; // opciono ("USER" ako nije prosleđeno)

  public RegisterRequest() {}
  public RegisterRequest(String email, String name, String password, String role) {
    this.email = email; this.name = name; this.password = password; this.role = role;
  }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getRole() { return role; }
  public void setRole(String role) { this.role = role; }
}