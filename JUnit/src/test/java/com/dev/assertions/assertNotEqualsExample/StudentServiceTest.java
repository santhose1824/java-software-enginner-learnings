package com.dev.assertions.assertNotEqualsExample;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

class StudentServiceTest {
    StudentService studentService = new StudentService();

    @Test
    public void getStudentsByIdTest(){
        Student student = new Student(1,"Santhose");

        studentService.addStudents(student);

        Student studentOne = studentService.getStudentById(1);

        // assertNotEquals(,studentOne.getId());

        // assertNotEquals("Santhose",studentOne.getStudentName());

        // assertNotEquals(student,studentOne);

        // assertNotEquals(1,studentOne.getId(),"Student ID is same");

        assertNotEquals("Hayagreevan",studentOne.getStudentName(),()->"Student name is same");

    }
}