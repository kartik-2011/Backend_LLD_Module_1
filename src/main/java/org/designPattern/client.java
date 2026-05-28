package org.designPattern;

import org.designPattern.builder.Builder;
import org.designPattern.builder.Student;
public class client {
    public static void main(String[] args){
        Builder builder = new Builder();
         builder.setName("Kartik");
         builder.setAge(25);
         builder.setBatch("iiitB2025");
         builder.setPsp(90.0);
         builder.setGradYear(2022 ) ;
         builder.setPhoneNo("123456789"); 

         Student student = new Student(builder);
         System.out.print("Hum bhi chal gye sahi jaara h sab");
    }
    
}
