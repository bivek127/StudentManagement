package com.bivek.student.controller;

import com.bivek.student.model.Student;
import com.bivek.student.view.StudentView;

import java.util.ArrayList;
import java.util.List;

public class StudentController {
    private List<Student> students = new ArrayList<>();
    private StudentView view = new StudentView();

    public void addStudent(Student s) {
        students.add(s);
        view.showMessage("Student added successfully.");
    }

    public void viewAll() {
        view.displayAll(students);
    }

    public void updateStudent(int id, String name, String course) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(name);
                s.setCourse(course);
                view.showMessage("Student updated.");
                return;
            }
        }
        view.showMessage("Student not found.");
    }

    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                view.showMessage("Student deleted.");
                return;
            }
        }
        view.showMessage("Student not found.");
    }
}
