package com.edu.uptc.main;

import java.util.Scanner;
import java.time.LocalDateTime;
import com.edu.uptc.persistence.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
//import java.time.*;

public class Main {

	public static void main(String[] args) {
		HandlingPersistence hand=new HandlingPersistence();
		Scanner sc= new Scanner(System.in);
		boolean condition=true;
		do {
			String menu="""
					1-see teachers
					2-see courses
					3-see students
					4-register matricula
					5-see matriculas
					6-update matricula
					7-delete matricula
					
					""";
			System.out.println(menu);
			System.out.println("enter one option");
			int op=sc.nextInt();
			sc.nextLine();
			switch (op) {
			case 1:
				System.out.println(hand.showTeachers());
				break;
			case 2:
				System.out.println(hand.showCourses());
				break;
			case 3:
				System.out.println(hand.showStudents());
				break;
			case 4:
				System.out.println("enter the courseCode");
				String courseCode = sc.nextLine();
				String existcourse=hand.findCourseName(courseCode);
				
				System.out.println("enter the numberId");
				int numberID = sc.nextInt();
				sc.nextLine();
				
				System.out.println("enter the studenteName");
				String studentName = sc.nextLine();
				
				System.out.println("enter the codeRegistrationRecord");
				String codeRegistrationRecord = sc.nextLine();
				
				System.out.println("enter the univerityCarrer");
				String univerityCarrer = sc.nextLine();
				
				String addC=hand.addMatricula(existcourse, numberID, studentName, codeRegistrationRecord, univerityCarrer);
				System.out.println(addC);
				break;
			case 5:
				System.out.println(hand.showMatriculas());
				break;
			case 6:
				System.out.println("enter the courseCode");
				String courseCode2 = sc.nextLine();
				String existcourse2=hand.findCourseName(courseCode2);
				
				System.out.println("enter the numberId");
				int numberID2 = sc.nextInt();
				sc.nextLine();
				
				System.out.println("enter the studenteName");
				String studentName2 = sc.nextLine();
				
				System.out.println("enter the codeRegistrationRecord");
				String codeRegistrationRecord2 = sc.nextLine();
				
				System.out.println("enter the univerityCarrer");
				String univerityCarrer2 = sc.nextLine();
				
				String addC2=hand.updateMatricula(existcourse2, numberID2, studentName2, codeRegistrationRecord2, univerityCarrer2);
				System.out.println(addC2);
				break;
			case 7:
				System.out.println("enter the codeRegistrationRecord of matricula for delete ");
				String delete= sc.nextLine();
				boolean deletem= hand.deleteMatricula(delete);
				if(deletem==true) {
					System.out.println("matricula delete sucessfully");
				}else {
					System.out.println("matricula dont delete try again");
				}
				break;
			case 8:
				System.out.println("thaks for use our servises, have you good day see you later");
				condition=false;
				break;

			default:
				break;
			}
			
			
		}while(condition);
		
		
		sc.close();

	}
	

}
