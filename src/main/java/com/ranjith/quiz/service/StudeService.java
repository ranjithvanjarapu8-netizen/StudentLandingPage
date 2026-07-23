
package com.ranjith.quiz.service;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ranjith.quiz.model.StudentList;
import com.ranjith.quiz.model.StudentPreview;
import com.ranjith.quiz.model.User;
import com.ranjith.quiz.repo.LoginRepo;
import com.ranjith.quiz.repo.StudeRepos;
import com.ranjith.quiz.repo.StudentPreviewRepo;

import jakarta.transaction.Transactional;

@Service
public class StudeService {
    @Autowired
    private StudeRepos repo;
    
    @Autowired
    private LoginRepo login;

    @Autowired
    private StudentPreviewRepo stupre;
    public List<StudentList> getAll() {
        return repo.findAll();
    }

    public StudentList addWithImage(StudentList prod, MultipartFile ImageFile) throws IOException {
    	
    	
    	
        if (ImageFile != null && !ImageFile.isEmpty()) {
            prod.setImageName(ImageFile.getOriginalFilename());
            prod.setImageType(ImageFile.getContentType());
            prod.setImageData(ImageFile.getBytes());
        }
        return repo.save(prod);
    }
    
    @Transactional
    public ResponseEntity<String> add(StudentList prod, String passwo, MultipartFile ImageFile) {
    	if (prod.getGmail() == null || prod.getGmail().isBlank()) {
            return new ResponseEntity<>("GMAIL IS REQUIRED", HttpStatus.BAD_REQUEST);
        }
    	Optional<User> stude = login.findByUserName(prod.getGmail());
    	if(!stude.isEmpty()) {
    		return new ResponseEntity<>("STUDENT PROFILE IS ALREADY EXIST WITH THIS MAIL SO TRY WITH ANOTHER",HttpStatus.BAD_REQUEST);
    	}
    	
    	
    	if (ImageFile != null && !ImageFile.isEmpty()) {
            prod.setImageName(ImageFile.getOriginalFilename());
            prod.setImageType(ImageFile.getContentType());
            try {
				prod.setImageData(ImageFile.getBytes());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
    	
    	StudentList savedStudent = repo.save(prod);
        User me = new User();
        me.setPassWord(passwo);
        me.setUserName(savedStudent.getGmail());
        me.setUsingStudent(savedStudent);
        me.setRole("User");
        me.setUserUsing(savedStudent.getName());
        login.save(me);
        
        StudentPreview stu = new StudentPreview();
        stu.setStudentName(savedStudent.getName());
        stu.setStudentRoll(savedStudent.getRollno());
        stupre.save(stu);
        
        return new ResponseEntity<>("STUDENT PROFILE IS CREATED",HttpStatus.CREATED);
    }


	public StudentList update(int id, StudentList newData) {

		StudentList existing = repo.findById(id)
	        .orElseThrow(() -> new RuntimeException("Product not found"));
	    existing.setName(newData.getName());
	    existing.setRollno(newData.getRollno());
	    existing.setMobileno(newData.getMobileno());
	    existing.setPlace(newData.getPlace());
	    existing.setBranch(newData.getBranch());
	    existing.setHeight(newData.getHeight());
	    existing.setWeight(newData.getWeight());
	    existing.setBloodgroup(newData.getBloodgroup());
	    existing.setImageType(newData.getImageType());
	    existing.setImageName(newData.getImageName());
	    existing.setImageData(newData.getImageData());

	    return repo.save(existing);
	}

	public StudentList getid(int id) {
		return repo.findById(id).orElse(null);
	}

	@Transactional
	public ResponseEntity<String> delbyid(int studentId) {

	    // 1️⃣ Find student
	    StudentList student = repo.findById(studentId)
	            .orElseThrow(() -> new RuntimeException("Student not found"));

	    Optional<User> userOpt = login.findByUserName(student.getGmail());
	    userOpt.ifPresent(login::delete);
	    Optional<StudentPreview> previewOpt =
	            stupre.findByStudentRoll(student.getRollno());
	    previewOpt.ifPresent(stupre::delete);
	    repo.delete(student);

	    return new ResponseEntity<>("DELETED", HttpStatus.OK);
	}


	public List<StudentList> searchStudents(String give) {
		return repo.searchStudent(give);
		
	}

	public List<Object[]> allbacklogs(int id) {
		return repo.allbacklogs(id);
		
	}

	public int deleteback(int studentid, String namesubject) {
		// TODO Auto-generated method stub
		 return repo.deletebacklog(studentid,namesubject);
	}

}
