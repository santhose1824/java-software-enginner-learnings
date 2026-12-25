package com.dev.assertions.assertThrowsExample;

import com.dev.exceptions.StudentNotFoundException;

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

    public Student getStudentByName(String name){
        return  students.stream()
                .filter((student )-> student.getStudentName().equals(name))
                .findFirst()
                .orElseThrow(()-> new StudentNotFoundException("There is no student with the given name"));
    }
}
