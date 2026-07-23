
package com.ranjith.quiz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BackLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String subjectCode;
	private String subjectName;
	private Integer semester;
	@ManyToOne
	@JoinColumn(name = "student_id")
	@JsonIgnore
	private StudentList student;
	public BackLog() {
    }
	
	public BackLog(Integer id, String subjectCode, String subjectName, Integer semester, StudentList student) {
		super();
		this.id = id;
		this.subjectCode = subjectCode;
		this.subjectName = subjectName;
		this.semester = semester;
		this.student = student;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSubjectCode() {
		return subjectCode;
	}

	public void setSubjectCode(String subjectCode) {
		this.subjectCode = subjectCode;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public Integer getSemester() {
		return semester;
	}

	public void setSemester(Integer semester) {
		this.semester = semester;
	}

	public StudentList getStudent() {
		return student;
	}

	public void setStudent(StudentList student) {
		this.student = student;
	}

	@Override
	public String toString() {
		return "backlogs [id=" + id + ", subjectCode=" + subjectCode + ", subjectName=" + subjectName + ", semester="
				+ semester + ", student=" + student + "]";
	}
	
}
