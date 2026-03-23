/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Print Report");
            System.out.println("6. Exit");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(input.nextLine());

                    System.out.print("Enter Mark: ");
                    int mark = Integer.parseInt(input.nextLine());

                    manager.addStudent(id, name, age, mark);
                    break;

                case "2":
                    System.out.print("Enter ID: ");
                    Student s = manager.searchStudent(input.nextLine());

                    if (s != null)
                        System.out.println("Found: " + s.name);
                    else
                        System.out.println("Not found!");
                    break;

                case "3":
                    System.out.print("Enter ID: ");
                    String uid = input.nextLine();

                    System.out.print("New Mark: ");
                    int newMark = Integer.parseInt(input.nextLine());

                    if (manager.updateStudent(uid, newMark))
                        System.out.println("Updated!");
                    else
                        System.out.println("Not found!");
                    break;

                case "4":
                    System.out.print("Enter ID: ");
                    if (manager.deleteStudent(input.nextLine()))
                        System.out.println("Deleted!");
                    else
                        System.out.println("Not found!");
                    break;

                case "5":
                    manager.printReport();
                    break;

                case "6":
                    System.exit(0);
            }
        }
    }
}