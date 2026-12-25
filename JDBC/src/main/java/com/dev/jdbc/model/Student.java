package com.dev.jdbc.model;

public class Student {
    private String studentName;
    private String email;
    private String department;
    private int age;


    public Student( String studentName, String email, String department, int age) {
        this.studentName = studentName;
        this.email = email;
        this.department = department;
        this.age = age;
    }


    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
