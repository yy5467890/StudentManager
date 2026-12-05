package com.example.studentmanager;

import java.util.ArrayList;
import java.util.Iterator;

public class Main {

    private static ArrayList<Student> students =
            new ArrayList<>();

    public static void main(String[] args) {

        Student s1 = new Student("001", "Alice", 18);
        Student s2 = new Student("002", "Bob", 17);
        Student s3 = new Student("003", "Charlie", 18);

        addStudent(s1);
        addStudent(s2);
        addStudent(s3);

        // 测试重复学号
        addStudent(new Student("001", "Alice2", 19));

        // 查找学生
        Student result = findById("002");

        if (result != null) {
            System.out.println(
                "找到学生：" + result.getName()
            );
        }

        // 删除学生
        boolean removed = removeById("002");
        System.out.println("删除成功：" + removed);

        // 展示剩余学生
        for (Student student : students) {
            System.out.println(
                student.getId() + " "
                + student.getName() + " "
                + student.getAge()
            );
        }
    }

    // TODO 1：添加学生，不能添加重复学号
    public static boolean addStudent(Student student) {
        
            if(students.contains(student)){
                
                return false;
                
            }
            
            students.add(student);
            System.out.println("添加成功");
            return true;
    

    }

    // TODO 2：根据学号查找学生
    public static Student findById(String id) {
        
        
        for (int i = 0; i < students.size(); i++) {
           if(students.get(i ).getId().equals(id)){
               
              return students.get(i);
           }
    
}
        
        return null;
    }

    // TODO 3：根据学号删除学生，使用 Iterator
    public static boolean removeById(String id) {
        
        Iterator<Student> it=students.iterator();
        while(it.hasNext()){
            Student stu=it.next();
            
            if(stu.getId().equals(id)){
                System.out.println("删除成功");
                it.remove();
                return true;
            }
            
            
            
        }
        
        return false;
    }
}

