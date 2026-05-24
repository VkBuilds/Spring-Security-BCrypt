package com.SB.SpringSecEX.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.SB.SpringSecEX.Entity.Users;
import com.SB.SpringSecEX.Repo.UserRepo;

@Service
public class UserDetailService implements UserDetailsService{
	
	@Autowired
	private UserRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Users stud = repo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User Not Found"));
		
		return new UserPrincipal(stud);
	}
	
	

}
