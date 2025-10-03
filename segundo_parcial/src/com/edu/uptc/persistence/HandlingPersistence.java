package com.edu.uptc.persistence;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.NodeList;
import org.w3c.dom.Document;

import com.edu.uptc.constants.CommonConstants;

import com.edu.uptc.model.*;
import com.edu.uptc.enums.ETypeFile;
import com.edu.uptc.interfaces.IActionFile;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class HandlingPersistence extends FileManager implements IActionFile{

	private List<Professor> ListProfessors;
	private List<Student> ListStudents;
	private List<Course> ListCourses;
	private List<Matricula> ListMatriculas;
	
	public HandlingPersistence(){
		this.ListCourses=new ArrayList<>();
		this.ListStudents=new ArrayList<>();
		this.ListProfessors=new ArrayList<>();
		this.ListMatriculas=new ArrayList<>();

		
        
        String xmlpath = config.getPathFiles().concat("parametrizaciones.xml");
        if(!new File(xmlpath).exists()) {
        	loadFile(ETypeFile.XML);
        }
        

        
        String jsonpath=config.getPathFiles().concat("persistence.json");
        if(!new File(jsonpath).exists()) {
        	loadFile(ETypeFile.JSON);
        }
        dumpFile(ETypeFile.JSON);
	}
	
	//0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000
	
	public String showTeachers() {
		loadFile(ETypeFile.XML);
		String teachers="";
		for (Professor prs : ListProfessors) {
			teachers+=prs.toString() + "\n";
		}
		if(teachers=="") {
			return "empty";
		}
		
		return teachers;
	}
	
	public String showCourses() {
		loadFile(ETypeFile.XML);
		String courses="";
		for (Course course : ListCourses) {
			courses+=course.toString() + "\n";
		}
		if(courses=="") {
			return "empty";
		}
		return courses;
	}
	
	public String showStudents() {
		loadFile(ETypeFile.XML);
		String students="";
		for (Student studen : ListStudents) {
			students+=studen.toString()+ "\n";
		}
		if(students=="") {
			return "empty";
		}
		return students;
	}
	
	public String findCourseName(String code) {
		String exist="dont find";
		for (Course course : ListCourses) {
			if(course.getName().equals(code)) {
				exist = course.getName();
			}
		}
		return exist;
	}
	
	public String addMatricula(String existcourse,int numberID,String studentName,String codeRegistrationRecord,String univerityCarrer) {
		this.ListMatriculas.add(new Matricula(existcourse, numberID, studentName, codeRegistrationRecord, univerityCarrer));
		return "added sucessfully";
	}
		
	public String updateMatricula(String existcourse,int numberID,String studentName,String codeRegistrationRecord,String univerityCarrer) {
		for (Matricula matricula : ListMatriculas) {
			if(matricula.getCodeRegistrationRecord().equals(codeRegistrationRecord)) {
				matricula.setNameCourse(existcourse);
				matricula.setNumberid(numberID);
				matricula.setStudentName(studentName);
				matricula.setUniversityCarrer(univerityCarrer);
				return "update sucessfully";
			}
		}
		return "matricula dont fine";
	}
	
	public String showMatriculas() {
		String matriculas="";
		for (Matricula matricula : ListMatriculas) {
			matriculas+=matricula.toString() + "\n";
		}
		
		return matriculas;
	}
	
	public boolean deleteMatricula(String delete) {
		boolean find=false;
		Matricula Matriculafordelete =null;
		for (Matricula matricula : ListMatriculas) {
			if(matricula.getCodeRegistrationRecord().equals(delete)) {
				Matriculafordelete = matricula;
			}
		}
		if(Matriculafordelete!=null) {
			this.ListMatriculas.remove(Matriculafordelete);
		}
		
		return find;
		
	}

//0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000
	@Override
	public void dumpFile(ETypeFile etypeFile) {
		
		
		
		/*if(etypeFile.equals(ETypeFile.JSON)) {
			dumpFileJson();*/
		
		
	}


	@Override
	public void loadFile(ETypeFile etypeFile) {
		
		if(etypeFile.equals(ETypeFile.XML)) {
			loadFilexml();
		}
		
		/*if(etypeFile.equals(ETypeFile.JSON)) {
			loadFileJSON();
		}*/
		
	}
		
//000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000
	
	
	
	private void loadFilexml() {
		try {
			File file=new File(config.getPathFiles().concat(config.getPathXML()));
			DocumentBuilderFactory buildfactory= DocumentBuilderFactory.newInstance();
			DocumentBuilder docbuilder=buildfactory.newDocumentBuilder();
			Document doc=docbuilder.parse(file);
			NodeList list= doc.getElementsByTagName(CommonConstants.NAME_TAG_COURSE);
			for(int i=0; i<list.getLength();i++) {
				String codeCourse =doc.getElementsByTagName("codeCourse").item(i).getTextContent();
				String nameCourse =doc.getElementsByTagName("nameCourse").item(i).getTextContent();
				String numberCreditsCourse =doc.getElementsByTagName("numberCreditsCourse").item(i).getTextContent();
				String numberSemesterCourse =doc.getElementsByTagName("numberSemesterCourse").item(i).getTextContent();
				
				int credits=Integer.parseInt(numberCreditsCourse);
				int semester=Integer.parseInt(numberSemesterCourse);
				this.ListCourses.add(new Course(codeCourse, nameCourse, credits, semester));
			}
			
			NodeList list2= doc.getElementsByTagName(CommonConstants.NAME_TAG_PROFESSOR);
			for(int i=0; i<list2.getLength();i++) {
				String codeProfessor =doc.getElementsByTagName("codeProfessor").item(i).getTextContent();
				String numberIDProfessor =doc.getElementsByTagName("numberIDProfessor").item(i).getTextContent();
				String fullNameProfessor =doc.getElementsByTagName("fullNameProfessor").item(i).getTextContent();
				String ageProfessor =doc.getElementsByTagName("ageProfessor").item(i).getTextContent();
				String universityDegreeProfessor =doc.getElementsByTagName("universityDegreeProfessor").item(i).getTextContent();
				
				int idProfessor=Integer.parseInt(numberIDProfessor);
				int ageProfe=Integer.parseInt(ageProfessor);
				this.ListProfessors.add(new Professor(codeProfessor, idProfessor, fullNameProfessor, ageProfe,universityDegreeProfessor));
			}
			
			NodeList list3= doc.getElementsByTagName(CommonConstants.NAME_TAG_STUDENT);
			for(int i=0; i<list3.getLength();i++) {
				String codeStudent =doc.getElementsByTagName("codeStudent").item(i).getTextContent();
				String numberIDStudent =doc.getElementsByTagName("numberIDStudent").item(i).getTextContent();
				String fullNameStudent =doc.getElementsByTagName("fullNameStudent").item(i).getTextContent();
				String ageStudent =doc.getElementsByTagName("ageStudent").item(i).getTextContent();
				
				int idStudent=Integer.parseInt(numberIDStudent);
				int ageStuden=Integer.parseInt(ageStudent);
				this.ListStudents.add(new Student(codeStudent, idStudent, fullNameStudent, ageStuden));
			}
		}catch(Exception e) {
			System.out.println(" have ocurred an error loading the archives try again");
		}
		
	}
	
	/*private void dumpFileJson() {
		String ruta=config.getPathFiles().concat(config.getPathJSON());
		StringBuilder json=null;
		List<String> records = new ArrayList<>();
		records.add(CommonConstants.OPENING_BRACKET);
		int contador=0;
		int total=ListWallets.size();
		for(Billetera bll: ListWallets.values()) {
			json=new StringBuilder();
			json.append("{");
			json.append(" \"code\":\"").append(escape(bll.getCodeAlphaNumeric())).append("\",");
			json.append("\"weight\":\"").append(String.valueOf(bll.getWeight())).append("\",");
			json.append("\"money\":\"").append(String.valueOf(bll.getMoney())).append("\",");
			json.append("\"day\":\"").append(bll.getDay().format(dt)).append("\",");
			json.append("}");
			
			contador++;
	        if (contador < total) {
	            json.append(",");
	        }
	        records.add(json.toString());
		}
			records.add("]");
			writer(ruta, records);
		
	}
	
	private String escape(String value) {
	    if (value == null) return "";
	    return value.replace("\\", "\\\\").replace("\"", "\\\"");
	}
	
	
	private void loadFileJSON() {
		List<String> contentInLine = this.reader(
				config.getPathFiles().concat(config.getPathJSON()))
				.stream().filter(line -> !line.equals("[") && !line.equals("]") &&
						!line.equals(CommonConstants.BREAK_LINE) &&
						!line.trim().isEmpty() && !line.trim().isBlank())
				.collect(Collectors.toList());
		for(String line: contentInLine) {
			line = line.replace("{", "").replace("},", "").replace("}", "");
			StringTokenizer tokens = new StringTokenizer(line, ",");
			while(tokens.hasMoreElements()){
				String code = this.escapeValue(tokens.nextToken().split(":")[1]);
				String weight = this.escapeValue(tokens.nextToken().split(":")[1]);
				String money = this.escapeValue(tokens.nextToken().split(":")[1]);
				String day = this.escapeValue(tokens.nextToken().split(":")[1]);
				
				int wt=Integer.parseInt(weight);
				double moneyp=Double.parseDouble(money);
				LocalDateTime ldt=LocalDateTime.parse(day, dt);
				this.ListWallets.put(code,new Billetera(code, wt, moneyp, ldt ));
			}
		}
	}
	
	private String escapeValue(String value) {
		return value.replace("\"", "");
	}
	*/
	
	
	
}
