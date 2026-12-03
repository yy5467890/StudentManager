package com.example.studentmanager;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("001", "Alice", 17);
        Student s2 = new Student("001", "Bob", 20);
        Student s3 = new Student("002", "Alice", 17);

        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));

        Set<Student> students = new HashSet<>();

        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println(students.size());
    }
}

