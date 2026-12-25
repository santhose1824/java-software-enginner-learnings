package com.dev.assertions.assertArrayEqualsExample;

public class Student {
    public int id;
    public String studentName;
    public String department;

    public Student(int id, String studentName,  String department) {
        this.id = id;
        this.studentName = studentName;
        this.department = department;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
