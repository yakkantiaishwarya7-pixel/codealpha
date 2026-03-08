package org.example;

public class Student {

    String name;
    int id;
    double marks;

    public Student(String name, int id, double marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
    }

    public void displayStudent() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}