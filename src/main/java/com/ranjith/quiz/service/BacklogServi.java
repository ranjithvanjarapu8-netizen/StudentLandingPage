
package com.ranjith.quiz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.BackLog;
import com.ranjith.quiz.model.StudentList;
import com.ranjith.quiz.model.User;
import com.ranjith.quiz.repo.BacklogRepo;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.repo.StudeRepos;

@Service
public class BacklogServi {
	@Autowired
	private BacklogRepo backrepo;
	
	@Autowired
	private StudeRepos StudRepo;
	
	@Autowired
	private LoginRepo login;

	public ResponseEntity<BackLog> addBackLog(String username, int studid, BackLog back) {
		User use = login.findByUserName(username).orElseThrow(() -> new RuntimeException("Sorry you are not Admin"));
		
		if(use.getRole().equals("Admin")) {
			StudentList student = StudRepo.findById(studid).orElseThrow(() -> new RuntimeException("Student not found"));
			back.setStudent(student);
			return new ResponseEntity<>(backrepo.save(back),HttpStatus.OK);}
		return new ResponseEntity<>(back,HttpStatus.NOT_ACCEPTABLE);
	}

	public List<BackLog> allBacklogs(int studid) {
		return backrepo.findAllBystudentid(studid);
		
	}

}
