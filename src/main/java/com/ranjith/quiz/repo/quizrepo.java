package com.ranjith.quiz.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ranjith.quiz.model.Questions;

@Repository
public interface quizrepo extends JpaRepository<Questions,Integer>{
	@Query(value = "SELECT * FROM questions q WHERE q.subject = :subject ORDER BY RAND() LIMIT :numQ",nativeQuery = true)
	List<Questions> finallrandombysubject(@Param("subject") String subject,@Param("numQ") int numQ);

}
