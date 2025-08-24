package com.univ.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.univ.entity.Transaction;
import com.univ.entity.Users;
import com.univ.service.TransactionService;
import com.univ.service.UserService;
import com.univ.util.APIResponse;

@CrossOrigin
@RestController
@RequestMapping("auth/admin")
public class AdminController {
	@Autowired
	private UserService userServ;
	@Autowired
	private TransactionService tser;
	
	@GetMapping("/home")
	public String home() {
		return "Hello!!!!";
	}
	
	@GetMapping("/userdata")
	public ResponseEntity<APIResponse> userdata(){
		List<Users> users= userServ.custlist('C');
		if(users!=null) 
			return ResponseEntity.ok(new APIResponse("List of Users",true,users));
		else 
			return ResponseEntity.ok(new APIResponse("No Users are available",false,null));
	}	

	@PutMapping("/changestatus/{uid}")
	public ResponseEntity<APIResponse> change(@PathVariable(value = "uid") Integer uid)
	{
		System.out.println(uid);
		Users user=userServ.get(uid);		
		user.setStatus(!user.getStatus());
		userServ.update(user);
		return ResponseEntity.ok(new APIResponse("Status changed..",true,user));
			
	}	
	
	@GetMapping("/translist/{uid}")
	public ResponseEntity<APIResponse> list(@PathVariable(value="uid") Integer uid)
	{
	Users user=userServ.get(uid);	
	List<Transaction>list= tser.list(user);
	if(list!=null) 
		return ResponseEntity.ok(new APIResponse("List of Transaction",true,list));
	else 
		return ResponseEntity.ok(new APIResponse("Transaction not found",false,null));
	
	}
}

//to run the admin section make the admin url then take the post and write the url so,that registraction done
//then login and then copy the token 
//go to authorization select bearer token and paste the token
//see the output
