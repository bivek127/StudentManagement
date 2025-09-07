package com.bivek.student;

import com.bivek.student.controller.StudentController;
import com.bivek.student.model.Student;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student\n2. View All\n3. Update\n4. Delete\n5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();
                    controller.addStudent(new Student(id, name, course));
                    break;
                case 2:
                    controller.viewAll();
                    break;
                case 3:
                    System.out.print("ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("New Course: ");
                    String newCourse = sc.nextLine();
                    controller.updateStudent(uid, newName, newCourse);
                    break;
                case 4:
                    System.out.print("ID to delete: ");
                    int did = sc.nextInt();
                    controller.deleteStudent(did);
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
}
