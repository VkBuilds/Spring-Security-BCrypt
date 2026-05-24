package com.SB.SpringSecEX.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
/*import org.springframework.security.web.csrf.CsrfToken;
*/import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SB.SpringSecEX.Entity.Users;
import com.SB.SpringSecEX.Service.UserService;

/*import jakarta.servlet.http.HttpServletRequest;
*/
@RestController
public class Controller {
	
	@Autowired
	private UserService service;
	
	
	//This is to get a CSRF token manually
	/*
	 * @GetMapping("/csrf-token") public CsrfToken getCSRF(HttpServletRequest
	 * request) { return (CsrfToken) request.getAttribute("_csrf"); }
	 */
	
	@GetMapping("/users")
	public List<Users> getUsers() {
		return service.getUsers();
	}
	
	@PostMapping("/addUser")
	public Users addUser(@RequestBody Users user) {
		
		return service.registerUser(user);
		
	}
}
