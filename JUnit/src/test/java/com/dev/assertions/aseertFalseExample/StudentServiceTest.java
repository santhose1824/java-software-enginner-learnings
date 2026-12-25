package com.dev.assertions.aseertFalseExample;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    StudentService studentService = new StudentService();

    @Test
    public void getStudentsTest(){
        List<Student> students =  studentService.getStudents();
        studentService.addStudents(new Student(1,"Santhose"));

        boolean actualResult = students.isEmpty();

         // assertFalse(actualResult);

        // assertFalse(actualResult,"Students list should not be empty");

        // assertFalse(()-> actualResult);

        // assertFalse(()-> actualResult, "Students list should be empty");

        // assertFalse(actualResult, ()-> "Student list is empty");

        assertFalse(()->actualResult,()-> "Students list is  empty");



    }
}