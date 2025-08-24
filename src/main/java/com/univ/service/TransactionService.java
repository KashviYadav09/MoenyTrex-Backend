package com.univ.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.univ.entity.Transaction;
import com.univ.entity.Users;
import com.univ.model.SearchModel;
import com.univ.model.TransactionModel;
import com.univ.repository.TransactionRepository;

@Service 
public class TransactionService {
	
	@Autowired
	private TransactionRepository trep;
	
	public Transaction save(TransactionModel model) {
		try {
			Transaction tr = new Transaction(model);
			tr.setCreated(LocalDate.now());
			Users userob = (Users)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			tr.setUser(userob);
			return trep.save(tr);
		} catch (Exception e) {
			System.out.println(e);
			return null;
		}
		
	}

	public Transaction get(int id) {
		try {
			return trep.findById(id).get();
			
		} catch (Exception e) {
			return null;
		}
	}

	public List<Transaction> list(Users userob) {
		try {
			return trep.findByUser(userob);
		} catch (Exception e) {
			return null;
			
		}
	}

	public Transaction update(Transaction tr) {
		return trep.save(tr);
		
	}

	public void delete(Transaction tr) {
		trep.delete(tr);
	}

	public List<Transaction> search(SearchModel model) {
		Users user=(Users)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Transaction> list = null;
		if(model.getType()==null)
			 list=trep.findByMonthANDYear(model.getMonth(),model.getYear(),user);
		else
			list=trep.findByMonthANDYearANDtype(model.getMonth()
					,model.getYear(),model.getType(),user);
		return list;
	}
}
