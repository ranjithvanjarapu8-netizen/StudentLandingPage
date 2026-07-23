package com.ranjith.quiz.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ranjith.quiz.model.PastQuiz;

public interface PastQuizRepo extends JpaRepository<PastQuiz,Integer>{

//	@Query("SELECT p from PastQuiz p WHERE  p.stude.id=:id ")
//	Optional<Object[]> findByStudeId(int id);

	@Query("SELECT p from PastQuiz p WHERE  p.title=:title ")
	Optional<PastQuiz> findByQuizName(String title);

}
