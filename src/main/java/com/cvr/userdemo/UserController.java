package com.cvr.userdemo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
	private UserService us;
	public UserController(UserService us) {
		this.us=us;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public void save(@RequestBody User user) {
		us.save(user);
	}
	@GetMapping("/{id}")
	public User find (@PathVariable Integer id) {
		return us.find(id).get();
	}
	@GetMapping
	public List<User> findAll(){
		return us.findAll();
	}
	
}
