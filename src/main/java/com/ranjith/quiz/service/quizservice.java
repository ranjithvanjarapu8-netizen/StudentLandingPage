package com.ranjith.quiz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.Questions;
import com.ranjith.quiz.repo.quizrepo;

@Service
public class quizservice {
	@Autowired
	quizrepo repo;
	public List<Questions> getall() {
		
		return repo.findAll();
	}

}
