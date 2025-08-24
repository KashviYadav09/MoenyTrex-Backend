package com.univ.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.univ.entity.Users;
import com.univ.model.LoginModel;
import com.univ.model.UserModel;
import com.univ.repository.UsersRepository;

@Service
public class UserService  implements UserDetailsService
{
   @Autowired
   private UsersRepository urep;
   
   public Users saveUser(UserModel model)
   {
	   try {
	   Users ob = new Users(model);
	   ob.setRole("ROLE_CUSTOMER");
	   Users user = urep.save(ob);
		  return user;
   }
	   catch(Exception e)
	   {
		   return null;
	   }
   }
   
   public Users checkLogin(LoginModel model)
   {
	   Users ob = urep.findByEmailAndPassword(model.getEmail(), model.getPassword());
	   if(ob!=null)
		   return ob;
	   else
		   return null;
   }
   
   public List<Users> custlist(char ch){
		if(ch=='C' || ch=='c')
			return urep.findByRole("ROLE_CUSTOMER");
		else
			return urep.findByRole("ROLE_ADMIN");
	}
   
@Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	Users ob = urep.findByEmail(username);
	 if(ob!=null)
		   return ob;
	   else
		   return null;
	
}

public Users get(Integer uid) {
	try {
		return urep.findById(uid).get();
	}catch(Exception e) {
		return null;
	}
}

public void update(Users user) {
	urep.save(user);
	
}

public List<Users> list()
{
	   return urep.findByRole("ROLE_CUSTOMER");
}
} 

