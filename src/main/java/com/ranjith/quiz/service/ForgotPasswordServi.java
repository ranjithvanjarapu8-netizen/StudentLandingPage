package com.ranjith.quiz.service;

import java.util.Date;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ranjith.quiz.model.User;
import com.ranjith.quiz.repo.ForgotPassRepo;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.model.ForgotPassword;
import com.ranjith.quiz.model.MailBody;
import com.ranjith.quiz.model.PassChange;

@Service
public class ForgotPasswordServi {
	@Autowired
	private ForgotPassRepo fprepo;
	
	@Autowired
	private LoginRepo logirep;
	
	@Autowired
	private emailService email;
	
	
	public int otp;
	public ResponseEntity<String> otpsent(String emailId) {

	    User user = logirep.findByUserName(emailId)
	            .orElseThrow(() ->
	                    new RuntimeException("EMAIL NOT REGISTERED"));

	    int otp = OtpGenerator();

	    ForgotPassword fp = fprepo.findByUserId(user.getId())
	            .orElse(new ForgotPassword());

	    fp.setUser(user);
	    fp.setOtp(otp);
	    fp.setExpirationTime(
	            new Date(System.currentTimeMillis() + 5 * 60 * 1000)
	    );

	    fprepo.save(fp);

	    MailBody mail = new MailBody();
	    mail.setTo(emailId);
	    mail.setSubject("OTP SENT FOR RESET");
	    mail.setBody(
	    	    "Hello,\n\n" +
	    	    "We received a request to reset your password.\n\n" +
	    	    "🔐 Your OTP is: " + otp + "\n\n" +
	    	    "⏳ Valid for: 5 minutes\n\n" +
	    	    "If you did not request this, please ignore this email.\n\n" +
	    	    "Thanks,\n" +
	    	    "Quiz App Support Team"
	    	);


	    email.sendSimpleMessage(mail);

	    return ResponseEntity.ok("OTP SENT SUCCESSFULLY");
	}

/*
	public ResponseEntity<String> otpsent(String emailId) {

	    User user = logirep.findByUserName(emailId)
	            .orElseThrow(() ->
	                    new RuntimeException("THIS MAIL IS NOT PRESENT GIVE THE CORRECT MAIL"));

	    int otp = OtpGenerator();

	    ForgotPassword fp = fprepo.findByUserId(user.getId());

	    fp.setUser(user);
	    fp.setOtp(otp);
	    fp.setExpirationTime(new Date(System.currentTimeMillis() + 5*60 * 1000));

	    // save OTP first
	    fprepo.save(fp);

	    MailBody mail = new MailBody();
	    mail.setTo(emailId);
	    mail.setSubject("OTP SENT FOR RESET");
	    mail.setBody("Your OTP is: " + otp);

	    email.sendSimpleMessage(mail);

	    return ResponseEntity.ok("OTP HAS BEEN SHARED TO YOUR MAIL");
	}*/

	public int OtpGenerator() {
		Random rand = new Random();
		return rand.nextInt(100_000,999_999);
	}
	
	public ResponseEntity<String> otpcheck(String email2, Integer otp) {
		
		User user = logirep.findByUserName(email2).orElseThrow(() -> 
        	new RuntimeException("THIS MAIL IS NOT PRESENT GIVE THE CORRECT MAIL")
				);
		Optional<ForgotPassword> fps = fprepo.findByUserId(user.getId());
		if((!fps.isEmpty())&&System.currentTimeMillis()>fps.get().getExpirationTime().getTime()) {
			
			return new ResponseEntity<>("TIME HAS BEEN EXPIRED FOR THIS OUTPUT",HttpStatus.OK);
		}
		if((!fps.isEmpty())&&!Objects.equals(fps.get().getOtp(),otp)){
			return new ResponseEntity<>("YOUR OTP IS INCORRECT, ENTER THE CORRECT",HttpStatus.OK);
		}
		
		return new ResponseEntity<>("YOUR OTP IS CORRECT SO YOU CAN RESET YOUR PASSWORD",HttpStatus.OK);
	}
//	@Transactional
//	public ResponseEntity<String> otpcheck(String email, Integer otp) {
//
//	    User user = logirep.findByUserName(email)
//	            .orElseThrow(() -> new RuntimeException("User not found"));
//
//	    ForgotPassword fps = user.getForgotpass();
//
//	    if (fps == null) {
//	        return new ResponseEntity<>("NO OTP FOUND", HttpStatus.BAD_REQUEST);
//	    }
//
//	    
//	    if (System.currentTimeMillis() > fps.getExpirationTime().getTime()) {
//	        user.setForgotpass(null);  
//	        logirep.save(user);
//	        return new ResponseEntity<>("OTP EXPIRED", HttpStatus.BAD_REQUEST);
//	    }
//
//	    
//	    if (!Objects.equals(fps.getOtp(), otp)) {
//	        return new ResponseEntity<>("INVALID OTP", HttpStatus.BAD_REQUEST);
//	    }
//
//	    
//	    user.setForgotpass(null);
//	    logirep.save(user);
//
//	    return new ResponseEntity<>("OTP VERIFIED", HttpStatus.OK);
//	}

	public ResponseEntity<String> change(String email2, PassChange pass) {
		User user = logirep.findByUserName(email2).orElseThrow(() -> 
    	new RuntimeException("THIS MAIL IS NOT PRESENT GIVE THE CORRECT MAIL")
			);
		if(!Objects.equals(pass.getPassword(), pass.getRepeatPassword())) {
			return new ResponseEntity<>("YOUR PASSWORD AND REPREAR PASSWORD OR NOT SAME PLEASE CHECK",HttpStatus.OK);
		}
		logirep.change(pass.getPassword(),user.getId());
		
		return new ResponseEntity<>("YOUR PASSWORD HAS BEED UPDATED PLEASE CHECK",HttpStatus.OK);
	}
}
