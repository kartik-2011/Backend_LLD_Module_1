package org.designPattern.builder;

public class Student {
    String name;
    int age;
    String univName;
    double psp;  
    String batch;
    int gradYear;
    String phoneNo;

    public Student(Builder builder){
        //validation start
         if(builder.getAge()<20){
            throw new RuntimeException("Age should not be less than 20"); 
         }
        if(builder.getGradYear()>2023 ){
            throw new RuntimeException("Grad Year should not be more than 2023");
        }
        //validation ends
        this.name = builder.getName();
        this.age = builder.getAge();
        this.gradYear =  builder.getGradYear(); 
    }
} 