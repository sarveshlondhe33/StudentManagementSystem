package com.student.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	private static List<Student> studentList;
	private static Scanner sc;
	public static void main(String[] args) {
		System.out.println("*************** Student Management System ***************");
		
		studentList = new ArrayList<Student>();
		sc = new Scanner(System.in);
		while(true) {
			System.out.println("******************* Welcome *******************");
			System.out.println("Select an option...");
			System.out.println("1. Register a Student");
			System.out.println("2. Find Student with studentId");
			System.out.println("3. List all student Information");
			System.out.println("4. List student Information in Sorted Order");
			System.out.println("5. Exit");
			int option = sc.nextInt();
		
			switch(option){
			case 1: 
				enrollStudent(sc);
				break;
			case 2: 
				findStudentById(sc);
				break;
			case 3:
				printAllStudentsData();
				break;
			case 4: 
				sortByName();
				break;
			case 5: 
				exit();
				break;
			
			default: System.out.println("Invalid Option selected!... Enter between 1 to 5");
			break;
			}
		}
}
	private static void exit() {
		// TODO Auto-generated method stub
		System.out.println("Bye bruvh!!!");
		System.exit(0);
		
	}
	private static void printAllStudentsData() {
		if(studentList.size()>0) {
		System.out.println("-----------------------print all student data------------------");
		for(Student student : studentList) {
			student.printStudentInfo();
		}
		System.out.println("End");
		}
		else
			System.err.println("Student list is empty");
		
	}
	private static void findStudentById(Scanner sc2) {
		// TODO Auto-generated method stub
		Student result = null;
		System.out.println("Enter the student Id");
		String studentId = sc2.next();
		try{result = studentList
				.stream()
				.filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
				.findFirst()
				.orElseThrow (()-> new RuntimeException("No Data Found"));
		}
		catch(RuntimeException e) {
			System.err.println("Student with ID "+ studentId+" Not Found");
		}
		result.printStudentInfo();
	}
	private static void enrollStudent(Scanner sc2) {
		
		System.out.println("Enter the student name");
		String studentName = sc2.next();
		
		System.out.println("Enter the student Age");
		int studentAge = sc2.nextInt();
		
		System.out.println("Enter the student Id");
		String studentId = sc2.next();
		
		Student newStudent = new Student(studentName, studentAge, studentId);
		while(true) {
		studentList.add(newStudent);
		
		System.out.println("Enter the course to be enrolled!!.. Type Done to Exit");
		
		String courseName= sc2.next();
		
		if(courseName.equalsIgnoreCase("done")) {
			break;
		}
		newStudent.enrollCourse(courseName);
		}
		
	}
		private static void sortByName() {
			Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName()); //{
				
				/*@Override
				public int compare(Student o1, Student o2) {
					return o1.getName().compareTo(o2.getName());
				}
			};*/
			Collections.sort(studentList, studentNameComparator);
			System.out.println(studentList);
		}

		public static Student findStudentById(String studentId) {
			Student result = null;
			try{result = studentList
					.stream()
					.filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
					.findFirst()
					.orElseThrow (()-> new RuntimeException("No Data Found"));
			}
			catch(RuntimeException e) {
				System.err.println("Student with ID "+ studentId+" Not Found");
			}
			return result;
		}
	}