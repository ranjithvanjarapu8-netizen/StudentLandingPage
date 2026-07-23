package com.ranjith.quiz.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class Answers {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer answer_id;
	private Integer response;
	private Integer question_no;
	public Answers(Integer answer_id, Integer response, Integer question_no) {
		super();
		this.answer_id = answer_id;
		this.response = response;
		this.question_no = question_no;
	}
	public Integer getAnswer_id() {
		return answer_id;
	}
	public void setAnswer_id(Integer answer_id) {
		this.answer_id = answer_id;
	}
	public Integer getResponse() {
		return response;
	}
	public void setResponse(Integer response) {
		this.response = response;
	}
	public Integer getQuestion_no() {
		return question_no;
	}
	public void setQuestion_no(Integer question_no) {
		this.question_no = question_no;
	}
	@Override
	public String toString() {
		return "Answers [answer_id=" + answer_id + ", response=" + response + ", question_no=" + question_no + "]";
	}
	

}
