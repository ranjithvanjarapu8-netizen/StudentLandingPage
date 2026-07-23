package com.ranjith.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.quiz.model.BackLog;
import com.ranjith.quiz.service.BacklogServi;
@CrossOrigin(origins = {"*","http://127.0.0.1:5501",
        "http://127.0.0.1:5500",
        "http://localhost:5501",
        "http://localhost:5500"})
@RestController
@RequestMapping("/Backlogs")
public class BacklogController {
	
	@Autowired
	private BacklogServi bserv;
	
	@PostMapping("/{username}/{studid}")
	public ResponseEntity<BackLog> addBackLog(@PathVariable String username,
												@PathVariable int studid,
												@RequestBody BackLog back){
		return bserv.addBackLog(username,studid,back);
	}
	
	@GetMapping("/{studid}")
	public List<BackLog> allBacklogs(@PathVariable int studid){
		return bserv.allBacklogs(studid);
	}
}
