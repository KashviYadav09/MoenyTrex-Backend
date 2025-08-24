package com.univ.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.univ.entity.ExpenseLimiter;
import com.univ.entity.Transaction;
import com.univ.entity.Users;
import com.univ.model.ExpenseLimiterModel;
import com.univ.model.SearchModel;
import com.univ.model.TransactionModel;
import com.univ.service.ExpenseService;
import com.univ.service.TransactionService;
import com.univ.util.APIResponse;

@CrossOrigin
@RestController
@RequestMapping("/auth/cust")
public class CustomerController {
	
	
	@Autowired
	private TransactionService tser;
	
	@Autowired
	private ExpenseService exser;
	
	@GetMapping("/home")
	public String homepage()
	{
		return "welcome to customer page";
	}
	
	@PostMapping("/savetrans")
	public ResponseEntity<APIResponse> save(@RequestBody TransactionModel model)
	{
		Transaction tr = tser.save(model);
		if(tr!=null)
	       return ResponseEntity.ok(new APIResponse("saved",true,tr));
		else
			 return ResponseEntity.ok(new APIResponse("not saved",false,null));
	}

	@GetMapping("/gettrans/{id}")
	public ResponseEntity<APIResponse> get(@PathVariable("id") int id){
		Transaction tr = tser.get(id);
		if(tr!=null) {
			return ResponseEntity.ok(new APIResponse("Transaction Saved",true,tr));
		}
		else
			return ResponseEntity.ok(new APIResponse("Transaction could not be Saved",false,null));
	}
	
	@GetMapping("/tranlist")
	public ResponseEntity<APIResponse> list(){
		Users userob = (Users)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Transaction> list = tser.list(userob);
		if(list!=null) {
			return ResponseEntity.ok(new APIResponse("List of Customers",true,list));
		}
		else
			return ResponseEntity.ok(new APIResponse("No Customers..",false,null));
	}

	@PutMapping("/updtrans/{id}")
	public ResponseEntity<APIResponse> get(@PathVariable("id") int id,@RequestBody TransactionModel model){
		Transaction tr = tser.get(id);
		if(tr!=null) {
			tr.update(model);
			tr=tser.update(tr);
			return ResponseEntity.ok(new APIResponse("Transaction updated..",true,tr));
		}
		else
			return ResponseEntity.ok(new APIResponse("Transaction could not be updated..",false,null));
	}

	@DeleteMapping("/deltrans/{id}")
	public ResponseEntity<APIResponse> delete(@PathVariable("id") int id){
		Transaction tr = tser.get(id);
		if(tr!=null) {
			tser.delete(tr);
			return ResponseEntity.ok(new APIResponse("Transaction Deleted.",true,null));
		}
		else
			return ResponseEntity.ok(new APIResponse("Transaction could not be Deleted..",false,null));
	}
	
	@PostMapping("/savelimit")
	public ResponseEntity<APIResponse> saveLimit(@RequestBody ExpenseLimiterModel model){
		System.out.println(model);
		ExpenseLimiter exp=exser.save(model);
		if(exp!=null) {
       
			return ResponseEntity.ok(new APIResponse("Expense limits is save now...", true, exp));
		}
		else 
			return ResponseEntity.ok(new APIResponse(" could not save limits...", false, null));
	}
	
	@GetMapping("/getlimit")
	public ResponseEntity<APIResponse> getlimit(){
		System.out.println("Controller runs");
		ExpenseLimiter exp=exser.get();
		if(exp!=null)
			return ResponseEntity.ok(new APIResponse("expense Limiter found...", true, exp));
		else 
			return ResponseEntity.ok(new APIResponse("Limit not found...", false, null));
	}
	@PutMapping("/updlimit/{id}/{limit}")
	public ResponseEntity<APIResponse> updatelimit(@PathVariable("id") int id,@PathVariable("limit") int limit){
		ExpenseLimiter exp=exser.get(id);
		if(exp!=null) {

			exp.setLimits(limit);
		    exp=exser.update(exp);
			return ResponseEntity.ok(new APIResponse("Limits updated...", true, exp));
		}
		else 
			return ResponseEntity.ok(new APIResponse("Limits could not be updated...", false, null));
	}
	@DeleteMapping("/dellimit/{id}")
	public ResponseEntity<APIResponse> deleteLimit(@PathVariable("id") int id) {
	    ExpenseLimiter exp = exser.get(id);
	    if (exp != null) {
	        exser.delete(exp);
	        return ResponseEntity.ok(new APIResponse("Limit is deleted...", true, null));
	    } else {
	        return ResponseEntity.ok(new APIResponse("Limit could not be deleted...", false, null));
	    }
	}
	
	@PostMapping("/searchtrans")
	public ResponseEntity<APIResponse> search(@RequestBody SearchModel model)
	{
		
		List<Transaction> lst=tser.search(model);
		if (lst != null) {
	        return ResponseEntity.ok(new APIResponse("Transaction Found", true, lst));
	    } else {
	        return ResponseEntity.ok(new APIResponse("Transaction not found", false, null));
	    }
		
	}
}
