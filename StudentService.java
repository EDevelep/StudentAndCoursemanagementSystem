package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentService {
    private StudentRepository repo = new StudentRepository();

    public void addStudent(String f, String l, String email, String batch) {
        Student s = new Student(IdGenerator.getStudentId(), f, l, email, batch);
        repo.save(s);
        System.out.println("Student Added!");
    }

    public void listStudents() {
        for (Student s : repo.findAll()) {
            System.out.println(s.getId() + " - " + s.getDisplayName());
        }
    }
}
