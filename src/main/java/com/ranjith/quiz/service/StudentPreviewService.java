package com.ranjith.quiz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.StudentPreview;
import com.ranjith.quiz.repo.StudentPreviewRepo;

@Service
public class StudentPreviewService {
	@Autowired
	private StudentPreviewRepo rep;

	public List<StudentPreview> get() {
		return rep.findAll();
	}

}
