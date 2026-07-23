package com.ranjith.quiz.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.PastQuiz;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.repo.PastQuizRepo;

import jakarta.transaction.Transactional;

@Service
public class PastQuizService {

	@Autowired
	private PastQuizRepo pastqrep;
	
	@Autowired
	private LoginRepo logi;
	
	@Transactional
	public ResponseEntity<List<String>> getpast(String username) {
		List<String> stu = logi.findTitlesByUserName(username);
		if(!stu.isEmpty()) {
			return new ResponseEntity<>(stu,HttpStatus.OK);
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.OK);
	}
//
//	public ResponseEntity<List<PastQuestions>> getpastque(int id) {
//		Optional<PastQuiz> pastqu = pastqrep.findById(id);
//		if(!pastqu.isEmpty()) {
//			return new ResponseEntity<>(pastqu.get().getQuestions())
//		}
//		return null;
//	}
//
//	return ResponseEntity.ok(
//	        stu.map(User::getPastQuizzes).orElse(List.of())
//	    );

	
	public ResponseEntity<?> getquepast(String title) {
	    Optional<PastQuiz> pastq = pastqrep.findByQuizName(title);

	    if (pastq.isEmpty()) {
	        return ResponseEntity.ok("Quiz not Present");
	    }
	    return ResponseEntity.ok(pastq.get());
	}
}
