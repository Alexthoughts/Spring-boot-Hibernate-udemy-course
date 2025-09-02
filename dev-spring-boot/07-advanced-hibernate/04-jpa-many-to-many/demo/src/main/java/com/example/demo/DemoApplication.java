package com.example.demo;

import com.example.demo.dao.AppDAO;
import com.example.demo.entity.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	//executed after the spring beans have been loaded
	public CommandLineRunner commandLineRunner (AppDAO appDAO) {
		return runner -> {
//			createCourseAndStudents(appDAO);
//			findCourseAndStudents(appDAO);
//			findStudentAndCourse(appDAO);
//			addMoreCoursesForStudents(appDAO);
//			deleteCourseById(appDAO);
			deleteStudentById(appDAO);
		};
	}

	private void deleteStudentById(AppDAO appDAO) {
		int id = 1;

		appDAO.deleteStudentById(id);
	}

	private void addMoreCoursesForStudents(AppDAO appDAO) {
		int id = 1;
		Student tempStudent = appDAO.findStudentAndCourseById(id);

		Course course = new Course("Manager course");
		Course course2 = new Course("Golf course");

		tempStudent.addCourse(course);
		tempStudent.addCourse(course2);

		appDAO.update(tempStudent);
	}

	private void findStudentAndCourse(AppDAO appDAO) {
		int id = 1;

		Student student = appDAO.findStudentAndCourseById(id);

		System.out.println(student);
		System.out.println(student.getCourses());
	}

	private void findCourseAndStudents(AppDAO appDAO) {
		int id = 10;
		Course tempCourse = appDAO.findCourseAndStudentById(id);
		System.out.println(tempCourse);
		System.out.println(tempCourse.getStudents());
	}

	private void createCourseAndStudents(AppDAO appDAO) {
		Course tempCourse = new Course("How to become a millioner");

		Student tempStudent1 = new Student("Ben", "Chilwell", "ben@email.com");
		Student tempStudent2 = new Student("Chris", "Hamford", "chris@email.com");

		tempCourse.addStudent(tempStudent1);
		tempCourse.addStudent(tempStudent2);

		appDAO.save(tempCourse);
	}

	private void deleteCourseAndReviewsById(AppDAO appDAO) {
		int id = 10;
		appDAO.deleteCourseAndReviewsById(id);
	}

	private void retrieveCourseAndReviews(AppDAO appDAO) {
		//get the course and reviews
		int id = 10;
		Course tempCourse = appDAO.findCourseAndReviewsByCourseId(id);
		//print the course
		System.out.println(tempCourse);
		//print the reviews
		System.out.println(tempCourse.getReviews());
	}

	private void createCourseAndReviews(AppDAO appDAO) {
		//create a course
		Course tempCourse = new Course("How to become a millioner");

		//add reviews
		tempCourse.addReview(new Review("Great course, i have earn my first dollar!"));
		tempCourse.addReview(new Review("Cool course"));
		tempCourse.addReview(new Review("That is a fraud, don't by this course!"));

		//save the course
		System.out.println("Saving the course");
		System.out.println(tempCourse);
		System.out.println(tempCourse.getReviews());

		appDAO.save(tempCourse);
	}

	private void deleteCourseById(AppDAO appDAO) {
		int id = 11;
		appDAO.deleteCourseById(id);
	}

	private void deleteInstructorById(AppDAO appDAO) {
		int id = 1;
		appDAO.deleteInstructorById(id);
	}

	private void updateCourse(AppDAO appDAO) {
		int id = 10;
		Course tempCourse = appDAO.findCourseById(id);
		System.out.println("Temp course: " + tempCourse);

		tempCourse.setTitle("VR Gaming");

		appDAO.updateCourse(tempCourse);
		System.out.println("Updated course: " + tempCourse);
	}

	private void updateInstructor(AppDAO appDAO) {
		int id = 1;

		Instructor tempInstructor = appDAO.findInstructorById(1);

		System.out.println("Updating the instructor: " + tempInstructor);

		tempInstructor.setLastName("Gomez");
		appDAO.updateInstructor(tempInstructor);

		System.out.println("Updated instructor: " + tempInstructor);
		System.out.println("DONE!");
	}

	private void findTheInstructorWithCoursesJoinFetch(AppDAO appDAO) {
		int theId = 1;

		//find the instructor
		System.out.println("Finding the instuctor " + theId);

		Instructor tempInstructor = appDAO.findInstructorByIdJoinFetch(theId);

		System.out.println("Temp instructor " + tempInstructor);
		System.out.println("the associated courses " + tempInstructor.getCourses());

		System.out.println("Done!");
	}

	private void findTheInstructorWithCourses(AppDAO appDAO) {
		int theId = 1;
		System.out.println("Finding instructor id: " + theId);
		Instructor tempInstructor = appDAO.findInstructorById(theId);

		List<Course> courses = appDAO.findCoursesByInstructorId(1);

		System.out.println("Temp instructor: " + tempInstructor);
		System.out.println("Courses: " + courses);

		System.out.println("Done!");
	}

	private void createInstructorWithCourses(AppDAO appDAO) {
		//create the instructor
		Instructor tempInstructor = new Instructor("Susan","Sens", "susan@email.com");

		//create instructor detail
		InstructorDetail tempInstructorDetail = new InstructorDetail("https://www.read.com/", "Reading");

		//associate the objects
		tempInstructor.setInstructorDetail(tempInstructorDetail);

		//create some courses
		Course tempCourse1 = new Course("Studing Java");
		Course tempCourse2 = new Course("Studing Photography");

		//add course to instructor
		tempInstructor.add(tempCourse1);
		tempInstructor.add(tempCourse2);

		//save the instructor
		//NOTE: this will also save the courses because of CascadeType.PERSIST
		System.out.println("Saving instructor: " + tempInstructor);
		System.out.println("The courses: " + tempInstructor.getCourses());
		appDAO.save(tempInstructor);

		System.out.println("Done!");
	}

	private void removeInstructorDetail(AppDAO appDAO) {
		appDAO.removeInstructorDetail(1);
	}

	private void findInstuctorDetai(AppDAO appDAO) {
		InstructorDetail instructorDetail = appDAO.findInstructorDetailById(1);
		System.out.println(
				"Instructor detail: " + instructorDetail +
						"Instructor: " + instructorDetail.getInstructor()
		);
	}

	private void removeInstuctor(AppDAO appDAO) {
		appDAO.removeInstructor(4);
	}

	private void findTheInstructor(AppDAO appDAO) {
		Instructor tempInstructor = appDAO.findInstructorById(2);
		System.out.println(
				"Instructor: " + tempInstructor
		);
	}

	private void createInstructor(AppDAO appDAO) {
		//create the instructor
		Instructor tempInstructor = new Instructor("Cris","Sens", "cris@email.com");

		//create instructor detail
		InstructorDetail tempInstructorDetail = new InstructorDetail("https://www.read.com/", "Reading");

		//associate the objects
		tempInstructor.setInstructorDetail(tempInstructorDetail);

		System.out.println("Saving instructor: " + tempInstructor);
		appDAO.save(tempInstructor);
	}

}
