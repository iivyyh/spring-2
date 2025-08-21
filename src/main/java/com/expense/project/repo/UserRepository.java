package com.expense.project.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;

import com.expense.project.domain.*;

public interface UserRepository extends JpaRepository<User, String> {
  Optional<User> findByEmail(String email);
}
