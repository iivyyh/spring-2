package com.expense.project.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.*;

import com.expense.project.domain.*;
public interface CategoryRepository extends JpaRepository<Category, String> {}
