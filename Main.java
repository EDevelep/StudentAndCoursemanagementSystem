package com.airtribe.learntrack;
import com.airtribe.learntrack.service.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        // add loop
        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Course");
            System.out.println("4. View Courses");
            System.out.println("5. Enroll Student");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("First Name: ");
                    String f = sc.nextLine();
                    System.out.print("Last Name: ");
                    String l = sc.nextLine();
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    System.out.print("Batch: ");
                    String b = sc.nextLine();
                    studentService.addStudent(f, l, e, b);
                    break;

                case 2:
                    studentService.listStudents();
                    break;

                case 3:
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    courseService.addCourse(cname);
                    break;

                case 4:
                    courseService.listCourses();
                    break;

                case 5:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    enrollmentService.enroll(sid, cid);
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Invalid option");
            }
        }
    }

}

