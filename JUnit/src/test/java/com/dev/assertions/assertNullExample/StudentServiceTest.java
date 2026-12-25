package com.dev.assertions.assertNullExample;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    StudentService studentService = new StudentService();

    @Test
    public void getStudentByIdTest(){
        // studentService.addStudents(new Student(1,"Santhose"));
        Student student = studentService.getStudentById(1);

        // assertNull(student);

        // assertNull(student,()->"There is a student is available with given id");

        assertNull(student,"The student list has student with id 1");



    }

}