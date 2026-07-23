package com.ranjith.quiz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class StudentPreview {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String studentName;
	private String studentRoll;
	
	public StudentPreview() {
		
	}
	public StudentPreview(Integer id, String studentName, String studentRoll) {
		super();
		this.id = id;
		this.studentName = studentName;
		this.studentRoll = studentRoll;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getStudentRoll() {
		return studentRoll;
	}
	public void setStudentRoll(String studentRoll) {
		this.studentRoll = studentRoll;
	}
	@Override
	public String toString() {
		return "StudentPreview [id=" + id + ", studentName=" + studentName + ", studentRoll=" + studentRoll + "]";
	}
	
}
