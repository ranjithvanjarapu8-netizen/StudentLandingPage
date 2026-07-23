package com.ranjith.quiz.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class ForgotPassword {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer fpId;
	private Integer otp;
	private Date expirationTime;
	
	@OneToOne
    @JoinColumn(name = "user_id", nullable = false)
	private User user;
	public ForgotPassword() {
		
	}
	public ForgotPassword(Integer fpId, Integer otp, Date expirationTime, User user) {
		super();
		this.fpId = fpId;
		this.otp = otp;
		this.expirationTime = expirationTime;
		this.user = user;
	}

	public Integer getFpId() {
		return fpId;
	}

	public void setFpId(Integer fpId) {
		this.fpId = fpId;
	}

	public Integer getOtp() {
		return otp;
	}

	public void setOtp(Integer otp) {
		this.otp = otp;
	}

	public Date getExpirationTime() {
		return expirationTime;
	}

	public void setExpirationTime(Date expirationTime) {
		this.expirationTime = expirationTime;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "ForgotPassword [fpId=" + fpId + ", otp=" + otp + ", expirationTime=" + expirationTime + ", user=" + user
				+ "]";
	}
	
}
