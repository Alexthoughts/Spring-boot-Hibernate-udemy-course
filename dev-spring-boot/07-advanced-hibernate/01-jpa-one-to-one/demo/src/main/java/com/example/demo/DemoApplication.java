package com.example.demo;

import com.example.demo.dao.AppDAO;
import com.example.demo.entity.Instructor;
import com.example.demo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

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
			removeInstructorDetail(appDAO);
		};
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
