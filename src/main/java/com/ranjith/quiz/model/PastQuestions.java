package com.ranjith.quiz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class PastQuestions {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String questionText;
	private String opt1;
	private String opt2;
	private String opt3;
	private String opt4;
	private Integer correctOpti;
	private Integer chosenOpti;
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "past_quiz_id")
	private PastQuiz pastQuiz;
	public PastQuestions() {
		
	}
	public PastQuestions(Integer id, String questionText, String opt1, String opt2, String opt3, String opt4,
			Integer correctOpti, Integer chosenOpti, PastQuiz pastQuiz) {
		super();
		this.id = id;
		this.questionText = questionText;
		this.opt1 = opt1;
		this.opt2 = opt2;
		this.opt3 = opt3;
		this.opt4 = opt4;
		this.correctOpti = correctOpti;
		this.chosenOpti = chosenOpti;
		this.pastQuiz = pastQuiz;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getQuestionText() {
		return questionText;
	}
	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}
	public String getOpt1() {
		return opt1;
	}
	public void setOpt1(String opt1) {
		this.opt1 = opt1;
	}
	public String getOpt2() {
		return opt2;
	}
	public void setOpt2(String opt2) {
		this.opt2 = opt2;
	}
	public String getOpt3() {
		return opt3;
	}
	public void setOpt3(String opt3) {
		this.opt3 = opt3;
	}
	public String getOpt4() {
		return opt4;
	}
	public void setOpt4(String opt4) {
		this.opt4 = opt4;
	}
	public Integer getCorrectOpti() {
		return correctOpti;
	}
	public void setCorrectOpti(Integer integer) {
		this.correctOpti = integer;
	}
	public Integer getChosenOpti() {
		return chosenOpti;
	}
	public void setChosenOpti(Integer integer) {
		this.chosenOpti = integer;
	}
	public PastQuiz getPastQuiz() {
		return pastQuiz;
	}
	public void setPastQuiz(PastQuiz pastQuiz) {
		this.pastQuiz = pastQuiz;
	}
	@Override
	public String toString() {
		return "PastQuestions [id=" + id + ", questionText=" + questionText + ", opt1=" + opt1 + ", opt2=" + opt2
				+ ", opt3=" + opt3 + ", opt4=" + opt4 + ", correctOpti=" + correctOpti + ", chosenOpti=" + chosenOpti
				+ ", pastQuiz=" + pastQuiz + "]";
	}
	
	
}
