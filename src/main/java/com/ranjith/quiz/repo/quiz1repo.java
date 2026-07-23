package com.ranjith.quiz.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ranjith.quiz.model.Quiz;
import com.ranjith.quiz.model.User;

public interface quiz1repo extends JpaRepository<Quiz,Integer>{
	
	List<Quiz> findByStude_Id(Integer id);
	
	@Query("""
		    SELECT q FROM Quiz q
		    JOIN FETCH q.questions
		    WHERE q.stude.id = :id
		""")
	Optional<Quiz> findByStude(Integer id);
	
	
	@Modifying
	@Query("DELETE FROM Quiz q WHERE q.stude = :user")
	void deleteByStude(@Param("user") User user);
}
