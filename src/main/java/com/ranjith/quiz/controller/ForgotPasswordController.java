package com.ranjith.quiz.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.model.PassChange;
import com.ranjith.quiz.service.ForgotPasswordServi;
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/forgot")
public class ForgotPasswordController {
	
	@Autowired
	private ForgotPasswordServi fpservi;
	
	@PostMapping("/{email}")
	public ResponseEntity<String> otpsent(@PathVariable String email){
		
		return fpservi.otpsent(email);
	}
	
	@PostMapping("/check/{email}/{otp}")
	public ResponseEntity<String> checkotp(@PathVariable String email,@PathVariable Integer otp){
		return fpservi.otpcheck(email,otp);
	}
	@PostMapping("/change/{email}")
	public ResponseEntity<String> change(@PathVariable String email,@RequestBody PassChange pass){
		return fpservi.change(email,pass);
	}
	
}
