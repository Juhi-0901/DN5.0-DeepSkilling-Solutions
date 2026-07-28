package com.deepskilling.mvc;

public class MVCTest {
    public static void main(String[] args) {
        Student s = new Student("SRM-2023-101", "Raktim", "A");
        StudentView view = new StudentView();
        StudentController controller = new StudentController(s, view);
        controller.updateView();

        System.out.println("Updating grade to A+ ...");
        controller.setStudentGrade("A+");
        controller.updateView();
    }
}
