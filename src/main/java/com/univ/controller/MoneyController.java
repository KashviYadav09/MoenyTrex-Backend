package com.univ.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.univ.config.JWTUtils;
import com.univ.entity.Users;
import com.univ.model.LoginModel;
import com.univ.model.LoginResponseModel;
import com.univ.model.UserModel;
import com.univ.service.UserService;
import com.univ.util.APIResponse;

@CrossOrigin
@RestController
@RequestMapping("/money")
public class MoneyController {
	public static APIResponse resp;
	@Autowired
	private UserService userv;
	
	@Autowired
	private JWTUtils jwt;
	
	@PostMapping("/save")
	public ResponseEntity<APIResponse> save(@RequestBody UserModel model)
	{
		Users ob = userv.saveUser(model);
		System.out.println("Controller runs...");
		if(ob!=null)
		{
			resp = new APIResponse("Users added successfully", true, ob);
			return ResponseEntity.ok(resp);
		}
		else
		{
			resp = new APIResponse("User could not be added", false, null);
			System.out.println(resp);
			return ResponseEntity.ok(resp);
		}
	}
	
	@GetMapping("/custlist")
	public ResponseEntity<APIResponse> list()
	{
		List<Users> list = userv.list();
		resp=new APIResponse("List of customer",true,list);
		return ResponseEntity.ok(resp);
	}
	
	@PostMapping("/login")
	public ResponseEntity<APIResponse> login(@RequestBody LoginModel model)
	{
		Users ob =userv.checkLogin(model);
		if(ob!=null)
		{
			String token = jwt.generateToken(model.getEmail());
			LoginResponseModel logmodel=new LoginResponseModel(ob.getName(),ob.getRole(),token);
			resp = new APIResponse("Welcome to the app",true,logmodel);
			return ResponseEntity.ok(resp);
		}
		else
		{
			resp = new APIResponse("Invalid credential",false,null);
			return ResponseEntity.ok(resp);
		}
	}
	
	@GetMapping("/wrongauth")
	public ResponseEntity<APIResponse> wrongAuth()
	{
		resp = new APIResponse("Unauthorised user",true,null);
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(resp);
	}
}
