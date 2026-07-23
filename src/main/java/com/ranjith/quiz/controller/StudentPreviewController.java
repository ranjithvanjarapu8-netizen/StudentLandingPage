package com.ranjith.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.model.StudentPreview;
import com.ranjith.quiz.service.StudentPreviewService;

@CrossOrigin(origins = {"http://127.0.0.1:5501",
        "http://127.0.0.1:5500",
        "http://localhost:5501",
        "http://localhost:5500"})
@RestController
@RequestMapping("/")
public class StudentPreviewController {
	@Autowired
	private StudentPreviewService ser;
	
	@GetMapping("/all")
	public ResponseEntity<List<StudentPreview>> get(){
		List<StudentPreview> li =ser.get();
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
}
