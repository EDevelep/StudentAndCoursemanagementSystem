package com.airtribe.learntrack.service;


import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {
    private final EnrollmentRepository repo = new EnrollmentRepository();

    public void enroll(int studentId, int courseId) {
        Enrollment e = new Enrollment(IdGenerator.getEnrollmentId(), studentId, courseId);
        repo.save(e);
        System.out.println("Enrolled Successfully!");
    }
}