package com.dev.assertions.assertionNotNullExample;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    StudentService studentService = new StudentService();


    @Test
    public void getStudentByIdTest(){

        studentService.addStudents(new Student(1,"Santhose"));


        Student student = studentService.getStudentById(1);

        // assertNotNull(student);

        // assertNotNull(student , "Student object is missing");

        assertNotNull(student,()->"Student is object is null");
    }

}