package com.ranjith.quiz.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ranjith.quiz.model.BackLog;

@Repository
public interface BacklogRepo extends JpaRepository<BackLog,Integer>{
	
	@Query("SELECT p from BackLog p WHERE p.student.id = :studid")
	List<BackLog> findAllBystudentid(@Param("studid")int studid);

}
