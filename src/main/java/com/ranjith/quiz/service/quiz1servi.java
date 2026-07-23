package com.ranjith.quiz.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.Answers;
import com.ranjith.quiz.model.PastQuestions;
import com.ranjith.quiz.model.PastQuiz;
import com.ranjith.quiz.model.QuestionWrapper;
import com.ranjith.quiz.model.Questions;
import com.ranjith.quiz.model.Quiz;
import com.ranjith.quiz.model.User;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.repo.PastQuizRepo;
import com.ranjith.quiz.repo.quiz1repo;
import com.ranjith.quiz.repo.quizrepo;

@Service
public class quiz1servi {
	
	@Autowired
	quiz1repo repo1;
	
	@Autowired
	quizrepo repo2;
	
	@Autowired
	LoginRepo repo3;
	
	@Autowired
	PastQuizRepo repo4;
	
	public ResponseEntity<String> createQuiz(Integer id, String subject, int numQ, String title) {
		List<Questions> li = repo2.finallrandombysubject(subject,numQ);
		
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(li);
		Optional<User> randomStudent = repo3.findByUsingStudent_Id(id);
		if(randomStudent.isEmpty()) return new ResponseEntity<>("STUDENT IS NOT AVAILABLE",HttpStatus.BAD_REQUEST);
		quiz.setStude(randomStudent.get());
		repo1.save(quiz);
		return new ResponseEntity<>("created",HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuestionWrapper>> get(String username) {
			Optional<User> userOpt = repo3.findByUserName(username);
			if (userOpt.isEmpty()) {
		        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		    }
			Optional<Quiz> ques = repo1.findByStude(userOpt.get().getId());
			if (ques.isEmpty()) {
		        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		    }
			List<Questions> quizques = ques.get().getQuestions();
			List<QuestionWrapper> questions = new ArrayList<>();
			for(Questions q: quizques) {
				QuestionWrapper qw = new QuestionWrapper(q.getQuestionId(),q.getQuestionText(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
				questions.add(qw);
			}
			
			return new ResponseEntity<>(questions,HttpStatus.OK);
	}
	
	@jakarta.transaction.Transactional(rollbackOn = Exception.class)
	public int score(List<Answers> answers, String username) {
		Optional<User> myuser = repo3.findByUserName(username);
		if(myuser.isEmpty()) {
				return 0;
			}
		int answ=0;
		int totalMarks = 0;
	    Optional<Quiz> activeQuiz = repo1.findByStude(myuser.get().getId());
	    if (activeQuiz.isEmpty()) {
	        return 0;
	    }
	    String quizTitle = activeQuiz.get().getTitle(); // ✅ FIX

		List<PastQuestions> pass = new ArrayList<>();
		for(Answers a: answers) {
			Optional<Questions> q = repo2.findById(a.getQuestion_no());
			if(q.isEmpty()) continue;
			totalMarks+=q.get().getMarks();
			if(Objects.equals(a.getResponse(),q.get().getCorrectOption())) {
				answ+=q.get().getMarks();
			}
			PastQuestions pastq = new PastQuestions();
			pastq.setQuestionText(q.get().getQuestionText());
			pastq.setOpt1(q.get().getOption1());
			pastq.setOpt2(q.get().getOption2());
			pastq.setOpt3(q.get().getOption3());
			pastq.setOpt4(q.get().getOption4());
			pastq.setChosenOpti(a.getResponse());
			pastq.setCorrectOpti(q.get().getCorrectOption());
			pass.add(pastq);
			
		}
		
	    PastQuiz pq = new PastQuiz();
	    pq.setTitle(quizTitle);
	    pq.setScore((float) answ);
	    pq.setTotalMarks(totalMarks);
	    pq.setStude(myuser.get());

	    // link questions to past quiz
	    for (PastQuestions pqn : pass) {
	        pqn.setPastQuiz(pq);
	    }
	    pq.setQuestions(pass);

	    // save past quiz (cascade saves questions)
	    repo4.save(pq);

	    repo1.deleteByStude(myuser.get());
	    return answ;
		
	}

}
