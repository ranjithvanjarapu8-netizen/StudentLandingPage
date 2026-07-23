package com.ranjith.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.service.PastQuizService;
@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/past")
public class PastQuizController {
	@Autowired
	private PastQuizService pasq;
	
	@GetMapping("/get/{username}")
	public ResponseEntity<List<String>> getpast(@PathVariable String username){
		return pasq.getpast(username);
	}
	
	
	@GetMapping("/quiz/{title}")
	public ResponseEntity<?> getquepast(@PathVariable String title){
		return pasq.getquepast(title);
	}
}
