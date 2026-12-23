package com.student.app;

public class Main {

	public static void main(String[] args) {
		System.out.println("*************** Student Management System ***************");
		System.out.println("******************* Welcome *******************");
		
		Student s1;
		s1= new Student("Kajal Talreja",22,"S-100");
		s1.enrollCourse("Java");
		s1.enrollCourse("Devops");
		s1.enrollCourse("DSA");
		//s1.enrollCourse("");
		
		//System.out.println(s1);
		s1.printStudentInfo();
		
		Student s2 = new Student("Uday Roy", 27,"S-101");
		s2.enrollCourse("Java");
		s2.enrollCourse("Devops");
		s2.enrollCourse("DSA");
		s2.printStudentInfo();
		
		Student s3 = new Student("Churli Goy", 29,"S-102");
		s3.enrollCourse("Java");
		s3.enrollCourse("Devops");
		s3.enrollCourse("DSA");
		s3.printStudentInfo();
	}

}
