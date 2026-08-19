package com.studentntmanagement;

public class Main {

    public static  void main(String[] args)
    {
        Student student1=new Student();

        student1.id=1;
        student1.name="Ruhan";
        student1.age=23;
        student1.course="Java Full Stack";

        Student student2=new Student();

        student2.id=2;
        student2.name="Siya";
        student2.age=25;
        student2.course="Python";

        student1.displayStudent();

        System.out.println("Student Data is....................");

        student2.displayStudent();
    }
}
