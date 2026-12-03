package com.example.studentmanager;

import java.util.Objects;

public class Student {

  // 1. 属性
  private final String id;
  private String name;
  private int age;

  // 2. 构造方法
  public Student(String id, String name, int age) {
    this.id = id;
    this.name = name;
    this.age = age;
  }

  // 3. Getter
  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  // 4. 你来完成 equals()
  @Override
  public boolean equals(Object obj) {

    if (this == obj) {
      return true;
    }

    if (obj == null || getClass() != obj.getClass()) {

      return false;

    }

    Student stu = (Student) obj;
    if (Objects.equals(this.getId(), stu.getId())) {
      return true;
    }

    // 在这里实现
    return false;
  }

  // 5. 你来完成 hashCode()
  @Override
  public int hashCode() {

    // 在这里实现
    return Objects.hash(this.getId());
  }
}
