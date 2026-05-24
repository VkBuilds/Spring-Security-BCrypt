package com.SB.SpringSecEX.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.SB.SpringSecEX.Entity.Users;
import com.SB.SpringSecEX.Repo.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo repo;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	public List<Users> getUsers(){
		return repo.findAll();
	}
	
	public Users registerUser(Users user){
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}

}
