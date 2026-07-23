package com.ranjith.quiz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.model.User;
import com.ranjith.quiz.service.LoginService;

@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/")
public class LoginController {
	@Autowired
	private LoginService loginservi;
	
	@GetMapping("/login")
	public ResponseEntity<?> login(@RequestParam String username,@RequestParam String pass){
		return loginservi.login(username,pass);
	}
	@PostMapping("/Admin")
	public ResponseEntity<String> addAdmin(@RequestBody User user){
		return loginservi.addAdmin(user);
	}
//	@GetMapping("/loging")
//	public ResponseEntity<String> check(@RequestParam String username,@RequestParam String pass){
//		return loginservi.check(username,pass);
//	}
	
	@DeleteMapping("/signout/username/{username}")
	public ResponseEntity<String> delete(@PathVariable String username){
		return loginservi.delete(username);
	}
	@DeleteMapping("/signout/id/{id}")
	public ResponseEntity<String> deletebyid(@PathVariable Integer id){
		return loginservi.deletebyid(id);
	}
}
