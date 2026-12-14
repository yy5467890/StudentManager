package com.example.studentapp;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    StudentService service = new StudentService();

    Stu alice = new Stu("Alice", 18, "001", 160);

    if (service.addStudent(alice)) {
      System.out.println("添加成功");
    } else {
      System.out.println("学号重复");
    }

    Stu result = service.findById("001");

    if (result != null) {
      System.out.println("找到学生：" + result.getName());
    } else {
      System.out.println("学生不存在");
    }
    service.updateStudent("001", "Tom", 20);
    
    Stu result2 = service.findById("002");

    if (result2 != null) {
      System.out.println("找到学生：" + result.getName());
    } else {
      System.out.println("学生不存在");
    } 
    service.printAllStudents();   
    
  }
}
