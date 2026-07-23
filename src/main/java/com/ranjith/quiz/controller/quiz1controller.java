package com.ranjith.quiz.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.model.Answers;
import com.ranjith.quiz.model.QuestionWrapper;
import com.ranjith.quiz.model.User;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.service.quiz1servi;

@CrossOrigin(origins = "*", allowCredentials = "false")
@RestController
@RequestMapping("/quiz1")
public class quiz1controller {
	
	@Autowired
	private quiz1servi quiz1serv;
	
	@Autowired
	private LoginRepo logirep;
	
	@GetMapping("/get/{username}")
	public ResponseEntity<List<QuestionWrapper>> get(@PathVariable String username) {
		return quiz1serv.get(username);
	}
	
	@PostMapping("/{username}/{id}/create")
	public ResponseEntity<String> createQuiz(@PathVariable String username,@PathVariable Integer id,
									@RequestParam String subject,@RequestParam int numQ,@RequestParam String title){
		Optional<User> user = logirep.findByUserName(username);
		if(!user.isEmpty()) {
			if("Admin".equals(user.get().getRole())) {
				return quiz1serv.createQuiz(id,subject,numQ,title);
			}
		}
		return new ResponseEntity<>("YOU CANT'T CREATE A NEW QUIZ",HttpStatus.BAD_REQUEST);
	}
	@PostMapping("/submit/{username}")
	public ResponseEntity<Integer> score(
	        @PathVariable String username,
	        @RequestBody List<Answers> answers) {
	    return ResponseEntity.ok(quiz1serv.score(answers,username));
	}

}
