/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Student
 */
public class Student extends Person {

    private String studentId;
    private int mark;
    String name;

    public Student(String id, String name, int age, int mark) {
        super(name, age);
        this.studentId = id;
        this.mark = mark;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getGrade() {
        if (mark >= 75) return "Distinction";
        else if (mark >= 50) return "Pass";
        else return "Fail";
    }
}
