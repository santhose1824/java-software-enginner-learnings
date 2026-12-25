package com.dev.assertions.assertArrayEqualsExample;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

    public List<String> getStudentNamesByDepartment(String department){
        return students.stream()
                .filter((student)->student.getDepartment().equals(department))
                .map(Student::getStudentName)
                .collect(Collectors.toList());
    }

    public List<Integer> getStudentIdByDepartment(String department){
        return students.stream()
                .filter((student)->student.getDepartment().equals(department))
                .map(Student::getId)
                .collect(Collectors.toList());
    }

}
