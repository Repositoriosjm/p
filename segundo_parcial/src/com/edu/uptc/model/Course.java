package com.edu.uptc.model;

public class Course {

	String code;
	String name;
	int numberCredits;
	int numberSemester;
	public Course(String code, String name, int numberCredits, int numberSemester) {
		super();
		this.code = code;
		this.name = name;
		this.numberCredits = numberCredits;
		this.numberSemester = numberSemester;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNumberCredits() {
		return numberCredits;
	}
	public void setNumberCredits(int numberCredits) {
		this.numberCredits = numberCredits;
	}
	public int getNumberSemester() {
		return numberSemester;
	}
	public void setNumberSemester(int numberSemester) {
		this.numberSemester = numberSemester;
	}
	@Override
	public String toString() {
		return "Course [code=" + code + ", name=" + name + ", numberCredits=" + numberCredits + ", numberSemester="
				+ numberSemester + "]";
	}
	
	
}
