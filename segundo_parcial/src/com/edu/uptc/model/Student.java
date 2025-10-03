package com.edu.uptc.model;

public class Student {

	String code;
	int numberId;
	String fullName;
	int age;
	public Student(String code, int numberId, String fullName, int age) {
		super();
		this.code = code;
		this.numberId = numberId;
		this.fullName = fullName;
		this.age = age;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public int getNumberId() {
		return numberId;
	}
	public void setNumberId(int numberId) {
		this.numberId = numberId;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Student [code=" + code + ", numberId=" + numberId + ", fullName=" + fullName + ", age=" + age + "]";
	}
	
	
	
}
