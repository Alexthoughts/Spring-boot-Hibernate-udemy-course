package com.hibernate.example.cruddemo;

import com.hibernate.example.cruddemo.dao.StudentDAO;
import com.hibernate.example.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner -> {
//			createStudent(studentDAO);
			createMultipleStudents(studentDAO);
//			readStudent(studentDAO);
//			queryForStudents(studentDAO);
//			queryForStudentsByLastName(studentDAO);
//			updateStudent(studentDAO);
//			deleteStudent(studentDAO);
//			deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		int numberOfDeletedRows = studentDAO.deleteAll();
		System.out.println(numberOfDeletedRows);
	}

	private void deleteStudent(StudentDAO studentDAO) {
		//find the student by id and delete it
		studentDAO.delete(6);
	}

	private void updateStudent(StudentDAO studentDAO) {
		//find the student
		Student theStudent = studentDAO.findById(2);
		System.out.println(theStudent);

		//update the student
		theStudent.setLastName("Brenton");
		studentDAO.update(theStudent);
	}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		//get a list of student
		List<Student> listOfStudents = studentDAO.findByLastName("Doe");

		//display a list
		for(Student student : listOfStudents) {
			System.out.println(student);
		}
	}

	private void queryForStudents(StudentDAO studentDAO) {
		//get a list of student
		List<Student> studentList = studentDAO.findAll();

		//display list of students
		for(Student tempStudent : studentList) {
			System.out.println(tempStudent);
		}
	}

	private void readStudent(StudentDAO studentDAO) {
		//create a student object
		System.out.println("Creating new student object ...");
		Student tempStudent4 = new Student("Mark", "Duck", "duffy@email.com");

		//save the student
		System.out.println("Saving the student ...");
		studentDAO.save(tempStudent4);

		//display id of the saved student
		int tempStudent4Id = tempStudent4.getId();
		System.out.println("Saved student id is: " + tempStudent4Id);

		//retrieve student based on the id
		System.out.println("Retrieving the student with id: " + tempStudent4Id);
		Student studentFromDB = studentDAO.findById(tempStudent4Id);

		//display student
		System.out.println("Found the student: " + studentFromDB);
	}

	private void createMultipleStudents(StudentDAO studentDAO) {
//		create multiple students
		System.out.println("Creating new student object ...");
		Student tempStudent1 = new Student("John", "Doe", "johndoe@email.com");
		Student tempStudent2 = new Student("Max", "Apple", "maxdoe@email.com");
		Student tempStudent3 = new Student("Ben", "Blueberry", "bendoe@email.com");

		//save the student object
		System.out.println("Saving the students ...");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);
	}

	private void createStudent(StudentDAO studentDAO) {

		//create the student object
		System.out.println("Creating new student object ...");
		Student tempStudent = new Student("Paul", "Doe", "pauldoe@email.com");

		//save the student object
		System.out.println("Saving the student ...");
		studentDAO.save(tempStudent);

		//display id of the saved student
		System.out.println("Saved student. Generated id: " + tempStudent.getId());
	}
}
