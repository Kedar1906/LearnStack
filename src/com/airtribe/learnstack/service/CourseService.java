package src.com.airtribe.learnstack.service;

import src.com.airtribe.learnstack.entity.Course;

import java.util.ArrayList;

public class CourseService {

    public void addCourse(ArrayList<Course> courses, int id, String name, String description, String durationinWeeks, boolean active) {
        for ( Course c : courses){
            if (c.getId() == id ){
                System.out.println("Course with this ID already exists.");
                return;
            }
        }
        courses.add(new Course(id, name, description,durationinWeeks, active));
    }

    public void updateCourseStatus(ArrayList<Course> courses, int id,boolean courseStatus) {
         for ( Course c : courses){
            if (c.getId() == id){
                c.setActive(courseStatus);
                return;
            }
        }
        System.out.println("Course with this ID not found.");
    }


    public void listCourses(ArrayList<Course> courses) {
        for ( Course c : courses){
            System.out.println("Course ID: " + c.getId() + " | Name: " + c.getName() + " | Description: " + c.getDescription() + " | Duration: " + c.getDurationinWeeks() + " | Active: " + c.getActive());
        }
    }
}
