package com.univ.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.univ.entity.ExpenseLimiter;
import com.univ.entity.Users;
import com.univ.model.ExpenseLimiterModel;
import com.univ.repository.ExpenseRepository;

@Service
public class ExpenseService 
{

	@Autowired
	private ExpenseRepository erep;

	

	public ExpenseLimiter get(int id) {
		// TODO Auto-generated method stub
		try {
			return erep.findById(id).get();
		}catch(Exception e) {
			return null;
		}
	}

	public ExpenseLimiter save(ExpenseLimiterModel model) {
		// TODO Auto-generated method stub
		try {
			ExpenseLimiter exp=new ExpenseLimiter(model);
			Users userob=(Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			exp.setUser(userob);
			return erep.save(exp);
		}catch(Exception e) {
			return null;
		}
	}


	public ExpenseLimiter update(ExpenseLimiter exp) {
		// TODO Auto-generated method stub
		return erep.save(exp);
	}

	public void delete(ExpenseLimiter exp) {
		// TODO Auto-generated method stub
		erep.delete(exp);
	}

	public ExpenseLimiter get() {
		// TODO Auto-generated method stub
		Users user=(Users)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Optional<ExpenseLimiter> op=erep.findByUser(user);
			if(op.isPresent())
				return op.get();
			else
				return null;
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		return null;
		}
	}
}
