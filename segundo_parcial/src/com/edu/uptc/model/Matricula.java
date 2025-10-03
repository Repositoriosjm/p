package com.edu.uptc.model;

public class Matricula {
	String NameCourse;
	int Numberid;
	String studentName;
	String codeRegistrationRecord;
	String universityCarrer;
	public Matricula(String nameCourse, int numberid, String studentName, String codeRegistrationRecord,
			String universityCarrer) {
		super();
		NameCourse = nameCourse;
		Numberid = numberid;
		this.studentName = studentName;
		this.codeRegistrationRecord = codeRegistrationRecord;
		this.universityCarrer = universityCarrer;
	}
	public String getNameCourse() {
		return NameCourse;
	}
	public void setNameCourse(String nameCourse) {
		NameCourse = nameCourse;
	}
	public int getNumberid() {
		return Numberid;
	}
	public void setNumberid(int numberid) {
		Numberid = numberid;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getCodeRegistrationRecord() {
		return codeRegistrationRecord;
	}
	public void setCodeRegistrationRecord(String codeRegistrationRecord) {
		this.codeRegistrationRecord = codeRegistrationRecord;
	}
	public String getUniversityCarrer() {
		return universityCarrer;
	}
	public void setUniversityCarrer(String universityCarrer) {
		this.universityCarrer = universityCarrer;
	}
	@Override
	public String toString() {
		return "Matricula [NameCourse=" + NameCourse + ", Numberid=" + Numberid + ", studentName=" + studentName
				+ ", codeRegistrationRecord=" + codeRegistrationRecord + ", universityCarrer=" + universityCarrer + "]";
	}
	
	

}
