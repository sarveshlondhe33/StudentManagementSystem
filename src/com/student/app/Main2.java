package com.student.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
	private static List<Student> studentList;
	
	public static void main(String[] args) {
		System.out.println("*************** Student Management System ***************");
		System.out.println("******************* Welcome *******************");
		studentList = new ArrayList<Student>();
		Student s1;
		s1= new Student("Kajal Talreja",22,"S-100");
		s1.enrollCourse("Java");
		s1.enrollCourse("Devops");
		s1.enrollCourse("DSA");
		
		
		Student s2 = new Student("Uday Roy", 27,"S-103");
		s2.enrollCourse("Java");
		s2.enrollCourse("Devops");
		s2.enrollCourse("DSA");
		
		
		Student s3 = new Student("Churli Goy", 29,"S-101");
		s3.enrollCourse("Java");
		s3.enrollCourse("Devops");
		s3.enrollCourse("DSA");
		
		Student s4 = new Student("Rul Roy", 29,"S-102");
		s4.enrollCourse("Java");
		s4.enrollCourse("Devops");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		//System.out.println(studentList);
		
		Student result = findStudentById("S-101");
		//System.out.println("Result: " + result);
		
		sortByName();
		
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


