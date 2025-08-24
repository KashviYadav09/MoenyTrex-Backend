package com.univ.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.univ.entity.Transaction;
import com.univ.entity.Users;
import com.univ.model.SearchModel;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

	List<Transaction> findByUser(Users userob);
	
	@Query("select t from Transaction t where Month(t.entrydate) = :month AND Year(t.entrydate)= :year AND t.user= :user")
	List<Transaction> findByMonthANDYear(int month, int year, Users user);

	@Query("select t from Transaction t where Month(t.entrydate) = :month AND Year(t.entrydate)= :year AND t.type = :type AND t.user= :user")
	List<Transaction> findByMonthANDYearANDtype(int month, int year, String type, Users user);
  
}
