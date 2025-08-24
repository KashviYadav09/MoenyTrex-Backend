package com.univ.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.univ.entity.ExpenseLimiter;
import com.univ.entity.Users;


@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseLimiter, Integer>{

	Optional<ExpenseLimiter> findByUser(Users user);

	

}
