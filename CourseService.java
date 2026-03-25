package com.airtribe.learntrack.service;


import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {
    private final CourseRepository repo = new CourseRepository();

    public void addCourse(String name) {
        Course c = new Course(IdGenerator.getCourseId(), name);
        repo.save(c);
        System.out.println("Course Added!");
    }

    public void listCourses() {
        for (Course c : repo.findAll()) {
            System.out.println(c.getId() + " - " + c.getName());
        }
    }
}