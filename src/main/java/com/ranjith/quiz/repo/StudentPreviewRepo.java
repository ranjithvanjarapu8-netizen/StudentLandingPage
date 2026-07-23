package com.ranjith.quiz.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ranjith.quiz.model.StudentPreview;

@Repository
public interface StudentPreviewRepo extends JpaRepository<StudentPreview,Integer> {

	Optional<StudentPreview> findByStudentRoll(String rollno);

}
