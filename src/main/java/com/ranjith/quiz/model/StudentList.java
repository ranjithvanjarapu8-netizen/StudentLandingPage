
package com.ranjith.quiz.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;

@Entity
public class StudentList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = Access.READ_ONLY)
    private Integer id;   // ✅ wrapper type
    private String name;
	private String rollno;
    private String mobileno;
    private String place;
    private String branch;
    private Float height;
    private Float weight;
    private String bloodgroup;
    private String imageName;
    private String imageType;
    private String gmail;
    @Lob
    private byte[] imageData;
    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<BackLog> backlog = new ArrayList<>();
    
    public StudentList() {
    	
    }
    public StudentList(Integer id, String name, String rollno, String mobileno, String place, String branch,
			Float height, Float weight, String bloodgroup, String imageName, String imageType,String gmail, byte[] imageData,
			List<BackLog> backlog) {
		super();
		this.id = id;
		this.name = name;
		this.rollno = rollno;
		this.mobileno = mobileno;
		this.place = place;
		this.branch = branch;
		this.height = height;
		this.weight = weight;
		this.bloodgroup = bloodgroup;
		this.imageName = imageName;
		this.imageType = imageType;
		this.gmail = gmail;
		this.imageData = imageData;
		this.backlog = backlog;
	}


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }


    public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	 public String getRollno() {
			return rollno;
		}

		public void setRollno(String rollno) {
			this.rollno = rollno;
		}

		public String getMobileno() {
			return mobileno;
		}

		public void setMobileno(String mobileno) {
			this.mobileno = mobileno;
		}

		public String getPlace() {
			return place;
		}

		public void setPlace(String place) {
			this.place = place;
		}

		public String getBranch() {
			return branch;
		}

		public void setBranch(String branch) {
			this.branch = branch;
		}

		public Float getHeight() {
			return height;
		}

		public void setHeight(Float height) {
			this.height = height;
		}

		public Float getWeight() {
			return weight;
		}

		public void setWeight(Float weight) {
			this.weight = weight;
		}

		public String getBloodgroup() {
			return bloodgroup;
		}

		public void setBloodgroup(String bloodgroup) {
			this.bloodgroup = bloodgroup;
		}


	public String getImageName() {
			return imageName;
		}

		public void setImageName(String imageName) {
			this.imageName = imageName;
		}

		public String getImageType() {
			return imageType;
		}

		public void setImageType(String imageType) {
			this.imageType = imageType;
		}

		public byte[] getImageData() {
			return imageData;
		}

		public void setImageData(byte[] imageData) {
			this.imageData = imageData;
		}
		

	public List<BackLog> getBacklog() {
			return backlog;
		}


		public void setBacklog(List<BackLog> backlog) {
			this.backlog = backlog;
		}


	public String getGmail() {
			return gmail;
		}
		public void setGmail(String gmail) {
			this.gmail = gmail;
		}
	@Override
	public String toString() {
		return "ListProduct [id=" + id + ", name=" + name + ", rollno=" + rollno + ", mobileno=" + mobileno + ", place="
				+ place + ", branch=" + branch + ", height=" + height + ", weight=" + weight + ", bloodgroup="
				+ bloodgroup + ", imageName=" + imageName + ", imageType=" + imageType + ", gmail=" + gmail
				+ ", imageData=" + Arrays.toString(imageData) + ", backlog=" + backlog + "]";
	}
}
