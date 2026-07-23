package com.ranjith.quiz.service;

import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.StudentList;
import com.ranjith.quiz.model.User;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.repo.StudeRepos;
import com.ranjith.quiz.repo.StudentPreviewRepo;

@Service
public class LoginService {
	@Autowired
	LoginRepo loginrepo;
	
	@Autowired
	StudeRepos stude;

	@Autowired
	StudentPreviewRepo stupre;
	public ResponseEntity<String> adduser(User user1) {
		loginrepo.save(user1);
		return new ResponseEntity<>("ADDED",HttpStatus.CREATED);
	}
	
	public ResponseEntity<String> addAdmin(User user){
		loginrepo.save(user);
		return new ResponseEntity<>("ADMIN ADDED",HttpStatus.CREATED);
	}
//	public ResponseEntity<String> check(String username, String pass) {
//		
//		List<User> li = loginrepo.findAll();
//		
//		String gma = stude.findAllBygmail(username);
//
//	    if (gma == null) {
//	        return new ResponseEntity<>("STUDENT NOT FOUND", HttpStatus.NOT_FOUND);
//	    }
//		
//		for(User u : li) {
//			
//			if(gma.equals(u.getUserUsing())&&u.getUserName().equals(username)) {
//				if(Objects.equals(u.getPassWord(), pass)) {
//					return new ResponseEntity<Objects.equals(u.getPassWord(), pass)>("CORRECT PASSWORD YOU CAN PROCEED",HttpStatus.OK);
//				}
//				else {
//					return new ResponseEntity<>("WRONG PASSWORD",HttpStatus.NOT_ACCEPTABLE);
//				}
//			}
//		}
//		return new ResponseEntity<>("USER NOT FOUND",HttpStatus.NOT_FOUND);
//	}

	public ResponseEntity<String> delete(String username) {
	    Optional<User> ranj = loginrepo.findByUserName(username);

	    if (ranj.isEmpty()) {
	        return new ResponseEntity<>("USER NOT FOUND", HttpStatus.NOT_FOUND);
	    }

	    loginrepo.deleteById(ranj.get().getId());
	    return new ResponseEntity<>("DELETED", HttpStatus.OK);
	}


	public ResponseEntity<String> deletebyid(Integer id) {
		Optional<User> ranj = loginrepo.findById(id);

	    if (ranj.isEmpty()) {
	        return new ResponseEntity<>("USER NOT FOUND", HttpStatus.NOT_FOUND);
	    }
	    

	    loginrepo.deleteById(id);
	    return new ResponseEntity<>("DELETED", HttpStatus.OK);
	}

	public ResponseEntity<?> login(String username, String pass) {
		Optional<User> stu = loginrepo.findByUserName(username);
		if(stu.isEmpty()) return new ResponseEntity<>("NO USER FOUND",HttpStatus.NOT_FOUND);
		else if(Objects.equals(stu.get().getPassWord(), pass)&&Objects.equals(stu.get().getRole(),"Admin")) {
			return new ResponseEntity<>(stupre.findAll(),HttpStatus.OK);
		}
		else {
			if(Objects.equals(stu.get().getPassWord(), pass)) {
				StudentList studid = stu.get().getUsingStudent();
				return new ResponseEntity<>(studid,HttpStatus.OK);
			}
			else {
				return new ResponseEntity<>("PASSWORD INCORRECT PLEASE REENTER",HttpStatus.BAD_REQUEST);
			}
		}
		
	}

	
}
