package com.univ.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.univ.entity.Users;

@Repository
public interface UsersRepository  extends JpaRepository<Users, Integer>{

	Users findByEmailAndPassword(String email,String password);
	
	List<Users> findByRole(String role);

	Users findByEmail(String username);
	
}
 