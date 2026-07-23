package com.ranjith.quiz.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Quiz {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	
	@ManyToMany
	private List<Questions> questions;
	
	@ManyToOne
	@JsonIgnore
	@JoinColumn(name = "stude_id")
	private User stude ;
	
	public Quiz() {
		
	}
	
	public Quiz(Integer id, String title, List<Questions> questions, User stude) {
		super();
		this.id = id;
		this.title = title;
		this.questions = questions;
		this.stude = stude;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<Questions> getQuestions() {
		return questions;
	}

	public void setQuestions(List<Questions> questions) {
		this.questions = questions;
	}
	

	public User getStude() {
		return stude;
	}

	public void setStude(User stude) {
		this.stude = stude;
	}

	@Override
	public String toString() {
		return "Quiz [id=" + id + ", title=" + title + ", questions=" + questions + ", stude=" + stude + "]";
	}
	
}
