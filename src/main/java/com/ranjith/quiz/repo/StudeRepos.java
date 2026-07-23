
package com.ranjith.quiz.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.ranjith.quiz.model.StudentList;

@Repository
public interface StudeRepos extends JpaRepository<StudentList,Integer>{
	@Query("SELECT p from StudentList p WHERE "+"LOWER(p.name) LIKE LOWER(CONCAT('%', :give , '%'))")
	List<StudentList> searchStudent(String give);

	@Query("SELECT p.subjectCode,p.semester,p.subjectName from BackLog p WHERE p.student.id = :id")
	List<Object[]> allbacklogs(int id);
	
	@Modifying
	@Transactional
	@Query(
	    "DELETE FROM BackLog p " +
	    "WHERE p.student.id = :studentid " +
	    "AND LOWER(p.subjectName) = LOWER(:namesubject)"
	)
	int deletebacklog(@Param("studentid") int studentid, @Param("namesubject") String namesubject);
	
	@Query("SELECT p.name from StudentList p WHERE p.gmail= :userName")
	String findAllBygmail(@Param("userName") String userName);
}