package com.student.app;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student{
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	public Student(String name, int age, String studentId) {
		super();
		if(validateAge(age)&&validateName(name)&&validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>(); //initialization of courses
		}
	}
	
	public void enrollCourse(String course) {
		if(validateCourseName(course)){
			if(!courses.contains(course) ) {
				courses.add(course);
				System.out.println ("Student enrolled to " + course + " sucessfully!!");
			}
			else {
				System.err.println("Student is already enrolled to the course: "+course);
			}
		}	
	}

	public void printStudentInfo() {
		System.out.println("===========Student Information==========");
		System.out.println("Student name: "+name);
		System.out.println("Student age: "+age);
		System.out.println("StudentId: "+studentId);
		System.out.println("Enrolled For: "+ courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}
	//Validation Methods
	public boolean validateAge(int age) {
		if(age>=19&&age<=35) {
			return true;
		}
		else {
			System.err.println("Invalid age!!! for enrolling to the class your age should be between 19 and 35");
			return false;
		}
	}
	
	public boolean validateName(String name) {
		//kajal KAJAL KaJaL
		String nameRegex = "^[a-zA-Z\\s]+$";      //^--> it should start with an alphabet  a-zA-Z--> any combinations of A-Z so for example KaJaL is allowed
		Pattern namePattern = Pattern.compile(nameRegex);   //reference variable
		Matcher nameMatcher = namePattern.matcher(name);
		if(nameMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invalid Name: Only Alphabets are allowed");
			return false;
		}
	}
	
	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-\\d+$"; //S-123
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if(studentIdMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invalid student id: Use the format S-0-9digits e.g. S-123");
			return false;
		}
	}
	
	public boolean validateCourseName(String course) {
		if(course.equalsIgnoreCase("Java")||course.equalsIgnoreCase("DSA")||course.equalsIgnoreCase("Devops")||course.equalsIgnoreCase("Selenium"))
		{
			return true;
		}
		else {
			System.err.println("Invalid Course Name!!! Please select a course from List [Java, DSA, Devops, Selenium]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}
	
	
	
}
