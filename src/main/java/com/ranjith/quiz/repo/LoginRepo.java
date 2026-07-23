package com.ranjith.quiz.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ranjith.quiz.model.PassChange;
import com.ranjith.quiz.model.User;

import jakarta.transaction.Transactional;

public interface LoginRepo extends JpaRepository<User,Integer>{

	Optional<User> findByUserName(String username);

	void deleteById(Integer id);
	
	@Query("""
			SELECT p.title
			FROM PastQuiz p
			WHERE p.stude.userName = :username
			""")
	List<String> findTitlesByUserName(@Param("username") String username);
	@Modifying
	@Transactional
	@Query("update User u set u.passWord =:pass where u.id = :id")
	void change(String pass,Integer id);
	
	
	Optional<User> findByUsingStudent_Id(Integer id);


}
