package com.example.studentapp;

public class Stu {
    
    private String name;
    private int age;
    private String id;
    private double high;

 public  Stu(){
	 
 }
 
 public  Stu(String name,int age,String id,double high){
	 this.name=name;
	 this.age=age;
	 this.id=id;
	 this.high=high;
	 
 }
 public String getName(){
	 return name;
 }
 public void setName(String name){
	 this.name=name;
 }
 public int getAge(){
	 return age;
 }
 public void setAge(int age){
	 this.age=age;
 }
 public String getId(){
	 return id;
 }
 public void setId(String id){
	 this.id=id;
 }
 public double gethigh(){
	 return high;
 }
 public void sethigh(double high){
	 this.high=high;
 }
 @Override
 public String toString(){
     return name+" "+age+" "+id+" "+high;
 }
    
}


