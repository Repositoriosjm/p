package com.edu.uptc.model;

public class Professor {
	
	String code;
	int numberid;
	String fullname;
	int age;
	String universityDegreee;
	public Professor(String code, int numberid, String fullname, int age, String universityDegreee) {
		super();
		this.code = code;
		this.numberid = numberid;
		this.fullname = fullname;
		this.age = age;
		this.universityDegreee = universityDegreee;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public int getNumberid() {
		return numberid;
	}
	public void setNumberid(int numberid) {
		this.numberid = numberid;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getUniversityDegreee() {
		return universityDegreee;
	}
	public void setUniversityDegreee(String universityDegreee) {
		this.universityDegreee = universityDegreee;
	}
	@Override
	public String toString() {
		return "Professor [code=" + code + ", numberid=" + numberid + ", fullname=" + fullname + ", age=" + age
				+ ", universityDegreee=" + universityDegreee + "]";
	}
	
	
	
	

}
