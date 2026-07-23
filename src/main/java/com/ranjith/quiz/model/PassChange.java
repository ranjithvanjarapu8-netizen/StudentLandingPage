package com.ranjith.quiz.model;

public class PassChange {
	private String password;
	private String repeatPassword;
	
	public PassChange() {
		
	}
	public PassChange(String password, String repeatPassword) {
		super();
		this.password = password;
		this.repeatPassword = repeatPassword;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRepeatPassword() {
		return repeatPassword;
	}
	public void setRepeatPassword(String repeatPassword) {
		this.repeatPassword = repeatPassword;
	}
	@Override
	public String toString() {
		return "PassChange [password=" + password + ", repeatPassword=" + repeatPassword + "]";
	}
}
