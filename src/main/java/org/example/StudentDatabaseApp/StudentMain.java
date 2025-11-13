package org.example.StudentDatabaseApp;

import static org.example.StudentDatabaseApp.AfterStudent.retryReadInt;

public class StudentMain {

    public static void main(String[] args) {

        int numOfStudents = retryReadInt("Enter number of new students to enroll: ");

        AfterStudent[] afterStudents = new AfterStudent[numOfStudents];
        for (int i = 0; i < numOfStudents; i++) {
            afterStudents[i] = new AfterStudent();
            afterStudents[i].enroll();
            afterStudents[i].payTuition();
            System.out.println(afterStudents[i]);
        }
//        // Ask how many new Students we want to add
//        System.out.print("Enter number of new students to enroll: ");
//        Scanner sc = new Scanner(System.in);
//        int numOfStudents = sc.nextInt();
//        AfterStudent[] students = new AfterStudent[numOfStudents];
//
//        // Create n number of new students
//        for (int n  = 0; n < numOfStudents; n++) {
//            students[n] = new AfterStudent();
//            students[n].enroll();
//            students[n].payTuition();
//        }
//
//        for (int n  = 0; n < numOfStudents; n++) {
//            System.out.println(students[n].toString());
//        }
    }

}