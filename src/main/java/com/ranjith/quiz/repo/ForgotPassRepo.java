package com.ranjith.quiz.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ranjith.quiz.model.ForgotPassword;

@Repository
public interface ForgotPassRepo extends JpaRepository<ForgotPassword,Integer>{
	
	@Query("select fp from ForgotPassword fp where fp.user.id=:id")
	 Optional<ForgotPassword> findByUserId(@Param("id") Integer id);

}
