/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.main;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    StudentManager manager = new StudentManager();

    @Test
    void testAddAndSearch() {
        manager.addStudent("1", "John", 20, 80);
        assertNotNull(manager.searchStudent("1"));
    }

    @Test
    void testSearchNotFound() {
        assertNull(manager.searchStudent("999"));
    }

    @Test
    void testUpdate() {
        manager.addStudent("1", "John", 20, 50);
        assertTrue(manager.updateStudent("1", 90));
    }

    @Test
    void testDelete() {
        manager.addStudent("1", "John", 20, 50);
        assertTrue(manager.deleteStudent("1"));
    }

    @Test
    void testDeleteNotFound() {
        assertFalse(manager.deleteStudent("999"));
    }

    @Test
    void testGrade() {
        Student s = new Student("1", "John", 20, 80);
        assertEquals("Distinction", s.getGrade());
    }
}
