/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Student
 */
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String id, String name, int age, int mark) {
        students.add(new Student(id, name, age, mark));
    }

    public Student searchStudent(String id) {
        for (Student s : students) {
            if (s.getStudentId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(String id, int newMark) {
        Student s = searchStudent(id);
        if (s != null) {
            s.setMark(newMark);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        Student s = searchStudent(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }

    public void printReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            System.out.println("ID: " + s.getStudentId());
            System.out.println("Name: " + s.name);
            System.out.println("Age: " + s.age);
            System.out.println("Mark: " + s.getMark());
            System.out.println("Grade: " + s.getGrade());
            System.out.println("----------------------");
        }
    }

    
}