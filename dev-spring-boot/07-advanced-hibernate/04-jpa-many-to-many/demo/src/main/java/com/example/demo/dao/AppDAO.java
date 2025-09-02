package com.example.demo.dao;

import com.example.demo.entity.Course;
import com.example.demo.entity.Instructor;
import com.example.demo.entity.InstructorDetail;
import com.example.demo.entity.Student;

import java.util.List;

public interface AppDAO {
    void save(Instructor instructor);
    Instructor findInstructorById(int theId);
    Course findCourseById(int theId);
    void removeInstructor(int theId);
    InstructorDetail findInstructorDetailById(int id);
    void removeInstructorDetail(int id);
    List<Course> findCoursesByInstructorId(int id);
    Instructor findInstructorByIdJoinFetch(int id);
    void updateInstructor(Instructor tempInstructor);
    void updateCourse(Course course);
    void deleteInstructorById(int id);
    void deleteCourseById(int id);
    void save (Course course);
    Course findCourseAndReviewsByCourseId(int id);
    void deleteCourseAndReviewsById(int id);
    Course findCourseAndStudentById(int id);
    Student findStudentAndCourseById(int id);
    void update (Student tempStudent);
    void deleteStudentById(int id);
}
