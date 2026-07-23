package com.ranjith.quiz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Questions {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer questionId;

	private String subject;
	private String difficulty;
	private String questionText;

	private String option1;
	private String option2;
	private String option3;
	private String option4;

	private Integer correctOption;
	private Integer marks;
	
	public Questions() {
		
	}
	public Questions(Integer questionId, String subject, String difficulty, String questionText, String option1,
			String option2, String option3, String option4, Integer correctOption, Integer marks) {
		super();
		this.questionId = questionId;
		this.subject = subject;
		this.difficulty = difficulty;
		this.questionText = questionText;
		this.option1 = option1;
		this.option2 = option2;
		this.option3 = option3;
		this.option4 = option4;
		this.correctOption = correctOption;
		this.marks = marks;
	}
	public Integer getQuestionId() {
		return questionId;
	}
	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getDifficulty() {
		return difficulty;
	}
	public void setDifficulty(String difficulty) {
		this.difficulty = difficulty;
	}
	public String getQuestionText() {
		return questionText;
	}
	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}
	public String getOption1() {
		return option1;
	}
	public void setOption1(String option1) {
		this.option1 = option1;
	}
	public String getOption2() {
		return option2;
	}
	public void setOption2(String option2) {
		this.option2 = option2;
	}
	public String getOption3() {
		return option3;
	}
	public void setOption3(String option3) {
		this.option3 = option3;
	}
	public String getOption4() {
		return option4;
	}
	public void setOption4(String option4) {
		this.option4 = option4;
	}
	public Integer getCorrectOption() {
		return correctOption;
	}
	public void setCorrectOption(Integer correctOption) {
		this.correctOption = correctOption;
	}
	public Integer getMarks() {
		return marks;
	}
	public void setMarks(Integer marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Questions [questionId=" + questionId + ", subject=" + subject + ", difficulty=" + difficulty
				+ ", questionText=" + questionText + ", option1=" + option1 + ", option2=" + option2 + ", option3="
				+ option3 + ", option4=" + option4 + ", correctOption=" + correctOption + ", marks=" + marks + "]";
	}
	
	

}
