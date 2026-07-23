package com.ranjith.quiz.controller;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ranjith.quiz.model.StudentList;
import com.ranjith.quiz.service.StudeService;

@CrossOrigin(origins = {"http://127.0.0.1:5501",
        "http://127.0.0.1:5500",
        "http://localhost:5501",
        "http://localhost:5500"})
@RestController
@RequestMapping("/Ranji")
public class StudeControll {

    @Autowired
    private StudeService servi;

    @GetMapping("/all")
    public ResponseEntity<List<StudentList>> getAll() {
        List<StudentList> list = servi.getAll();
        return ResponseEntity.ok(list);
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentList> getStudentImage(@PathVariable int id) {

    	StudentList s = servi.getid(id);

        if (s == null) {
            return ResponseEntity.notFound().build();
        }

        return new ResponseEntity<>(s,HttpStatus.FOUND);
    }
    @GetMapping("/image/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable int id) {

    	StudentList p = servi.getid(id);

        if (p == null || p.getImageData() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .ok()
                .header("Content-Type", p.getImageType())
                .body(p.getImageData());
    }


//    @GetMapping("/{id}")
//    public ResponseEntity<ListProduct> getbyid(@PathVariable int id){
//    	ListProduct get = servi.getid(id);
//    	if(get!=null) return new ResponseEntity<>(get,HttpStatus.OK);
//    	else {
//    		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    	}
//    	
//    }
//    @PostMapping(
//            value = "/add",
//            consumes = "multipart/form-data"
//        )
//    public ResponseEntity<ListProduct> add(@RequestPart("student") ListProduct prod,
//            @RequestPart(value = "image", required = false) MultipartFile ImageFile){
//    	ListProduct save = servi.add(prod,ImageFile);
//    	return new ResponseEntity<>(save,HttpStatus.CREATED);
//    }
    @PostMapping(value = "/add", consumes = "multipart/form-data")
    public ResponseEntity<String> addStudent(
            @RequestPart("student") StudentList prod,
            @RequestParam("passwo") String passwo,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {

        return servi.add(prod, passwo, imageFile);
    }


    @PostMapping(value = "/addWithImage", consumes = "multipart/form-data")
    public ResponseEntity<StudentList> addWithImage(
            @RequestPart("product") StudentList prod,
            @RequestPart("imageFile") MultipartFile imageFile) throws IOException {

        return new ResponseEntity<>(servi.addWithImage(prod, imageFile), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentList> update(@PathVariable int id,@RequestBody StudentList newData){
    	StudentList saved = servi.update(id,newData);
    	return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletebyid(@PathVariable int id){
    	return servi.delbyid(id);
    }
    @GetMapping("/Students/Search")
    public ResponseEntity<List<StudentList>> serchStudents(@RequestParam String give){
    	List<StudentList> Students = servi.searchStudents(give);
    	return new ResponseEntity<>(Students,HttpStatus.OK);
    }
    
    @GetMapping("/back/{id}")
    public List<Object[]> allbacklogs(@PathVariable int id){
   	return servi.allbacklogs(id);
    }
    
    @DeleteMapping("/{studentid}/{namesubject}")
    public String deleteback(@PathVariable int studentid,@PathVariable String namesubject) {
    	servi.deleteback(studentid,namesubject);
    	return "DELETED";
    }
}
