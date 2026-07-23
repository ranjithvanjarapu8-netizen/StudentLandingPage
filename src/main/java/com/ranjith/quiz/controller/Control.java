package com.ranjith.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.model.Questions;
import com.ranjith.quiz.service.quizservice;
@CrossOrigin(origins = {"http://127.0.0.1:5501",
        "http://127.0.0.1:5500",
        "http://localhost:5501",
        "http://localhost:5500"})
@RestController
@RequestMapping("/questions")
public class Control {
	@Autowired
	private quizservice servi;
	@GetMapping("/all")
	public List<Questions> getquestions() {
		return servi.getall();
	}
}
