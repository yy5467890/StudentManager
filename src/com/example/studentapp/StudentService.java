package com.example.studentapp;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentService {

  private ArrayList<Stu> students = new ArrayList<>();

  public StudentService() {
    students = new ArrayList<>();
  }

  public boolean addStudent(Stu student) {
    if (students.contains(student)) {
      return false;
    }

    students.add(student);
    return true;
  }

  public Stu findById(String id) {
    for (int i = 0; i < students.size(); i++) {
      if (students.get(i).getId().equals(id)) {
        return students.get(i);
      }
      
    }

    return null;
  }

  public boolean removeById(String id) {
    // 在这里实现

    Iterator<Stu> it = students.iterator();

    while (it.hasNext()) {
      Stu stu = it.next();

      if (stu.getId().equals(id)) {
        it.remove();
        System.out.println("删除成功");
        return true;
      }
    }
    System.out.println("删除失败");
    return false;

  }
  public boolean updateStudent(
    String id,
    String newName,
    int newAge
) {
    Stu student = findById(id);

    if (student == null) {
        return false;
    }

    if (newName == null || newName.isEmpty()) {
        return false;
    }

    if (newAge < 0 || newAge > 150) {
        return false;
    }

    student.setName(newName);
    student.setAge(newAge);

    return true;
}
  
  public void printAllStudents() {
    for (Stu student : students) {
        System.out.println(
            student.getId() + " " +
            student.getName() + " " +
            student.getAge()
        );
    }
}}
