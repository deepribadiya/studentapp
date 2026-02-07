package com.example.studentapp.model;


import jakarta.persistence.*;

@Entity
@Table(name = "stud_details")
public class StudentDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "r_no")
    private int rollno;

    @Column(name = "name")
    private String name;

    @Column(name = "age")
    private int age;

    public StudentDetails() {

    }

    public StudentDetails(int rollno, String name, int age) {
        this.rollno = rollno;
        this.name = name;
        this.age = age;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
