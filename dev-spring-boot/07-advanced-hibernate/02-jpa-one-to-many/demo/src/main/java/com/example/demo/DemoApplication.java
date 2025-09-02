package com.example.demo;

import com.example.demo.dao.AppDAO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Instructor;
import com.example.demo.entity.InstructorDetail;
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
//			createInstructor(appDAO);
//			findTheInstructor(appDAO);
//			removeInstuctor(appDAO);
//			findInstuctorDetai(appDAO);
//			removeInstructorDetail(appDAO);
//			createInstructorWithCourses(appDAO);
//			findTheInstructorWithCourses(appDAO);
//			findTheInstructorWithCoursesJoinFetch(appDAO);
//			updateInstructor(appDAO);
//			updateCourse(appDAO);
//			deleteInstructorById(appDAO);
			deleteCourseById(appDAO);
		};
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
