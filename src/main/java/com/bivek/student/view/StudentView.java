package com.bivek.student.view;

import com.bivek.student.model.Student;

import java.util.List;

public class StudentView {
    public void displayStudent(Student s) {
        System.out.println("ID: " + s.getId() + ", Name: " + s.getName() + ", Course: " + s.getCourse());
    }

    public void displayAll(List<Student> students) {
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            displayStudent(s);
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
