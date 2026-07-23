package com.ranjith.quiz.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class PastQuiz {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	private Float score;
	private Integer totalMarks;
	@OneToMany(mappedBy="pastQuiz", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<PastQuestions> questions;
	
	@ManyToOne
	@JsonIgnore
    @JoinColumn(name = "user_id")
    private User stude;
	public PastQuiz() {
		
	}
	public PastQuiz(Integer id, String title, Float score, Integer totalMarks, List<PastQuestions> questions,
			User stude) {
		super();
		this.id = id;
		this.title = title;
		this.score = score;
		this.totalMarks = totalMarks;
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

	public Float getScore() {
		return score;
	}

	public void setScore(Float score) {
		this.score = score;
	}

	public Integer getTotalMarks() {
		return totalMarks;
	}

	public void setTotalMarks(Integer totalMarks) {
		this.totalMarks = totalMarks;
	}

	public List<PastQuestions> getQuestions() {
		return questions;
	}

	public void setQuestions(List<PastQuestions> questions) {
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
		return "PastQuiz [id=" + id + ", title=" + title + ", score=" + score + ", totalMarks=" + totalMarks
				+ ", questions=" + questions + ", stude=" + stude + "]";
	}
	
	
}
