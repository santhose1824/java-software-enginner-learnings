package com.dev.assertions.assertNotEqualsExample;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudents(Student student) {
        students.add(student);
    }

    public List<Student> getStudents(){
        return this.students;
    }

    public Student getStudentById(int id){
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
