package com.dev.assertions.assertTrueExample;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {


    @Test
    public void getStudentsTest(){
        StudentService studentService = new StudentService();
        List<Student> students = studentService.getStudents();
        // students.add(new Student(1,"Santhose"));

        boolean actualResult = students.isEmpty();

        // assertTrue(actualResult);

        // assertTrue(() ->  actualResult);

        // assertTrue(actualResult,"Students list is empty");

        //  assertTrue(()->actualResult,"Students list is empty");

        // assertTrue(actualResult, ()->"List of students is not empty");

        assertTrue(()-> actualResult, ()-> "List is not empty");
    }
}