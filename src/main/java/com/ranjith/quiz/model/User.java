package com.ranjith.quiz.model;


import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String userName;
	private String passWord;
	private String userUsing;
	private String role;
	
	@OneToOne
	private StudentList usingStudent;
	@OneToMany(mappedBy = "stude",
	           cascade = CascadeType.ALL,
	           fetch = FetchType.EAGER)
    @JsonIgnore
    
    private List<PastQuiz> pastQuizzes = new ArrayList<>();
	
	@OneToOne(mappedBy = "user")
	private ForgotPassword forgotpass;
	
	public User() {
		
	}
	
	public User(Integer id, String userName, String passWord, String userUsing, StudentList usingStudent,
			List<PastQuiz> pastQuizzes, ForgotPassword forgotpass) {
		super();
		this.id = id;
		this.userName = userName;
		this.passWord = passWord;
		this.userUsing = userUsing;
		this.usingStudent = usingStudent;
		this.pastQuizzes = pastQuizzes;
		this.forgotpass = forgotpass;
	}
	public User(String role) {
		super();
		this.role = role;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassWord() {
		return passWord;
	}
	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}
	
	public String getUserUsing() {
		return userUsing;
	}
	public void setUserUsing(String userUsing) {
		this.userUsing = userUsing;
	}
	
	public StudentList getUsingStudent() {
		return usingStudent;
	}
	public void setUsingStudent(StudentList usingStudent) {
		this.usingStudent = usingStudent;
	}
	
	public List<PastQuiz> getPastQuizzes() {
		return pastQuizzes;
	}
	public void setPastQuizzes(List<PastQuiz> pastQuizzes) {
		this.pastQuizzes = pastQuizzes;
	}
	public ForgotPassword getForgotpass() {
		return forgotpass;
	}
	public void setForgotpass(ForgotPassword forgotpass) {
		this.forgotpass = forgotpass;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", userName=" + userName + ", passWord=" + passWord + ", userUsing=" + userUsing
				+ ", role=" + role + ", usingStudent=" + usingStudent + ", pastQuizzes=" + pastQuizzes + ", forgotpass="
				+ forgotpass + "]";
	}
}
