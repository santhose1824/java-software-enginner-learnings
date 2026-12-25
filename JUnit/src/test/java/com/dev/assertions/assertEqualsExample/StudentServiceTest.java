package com.dev.assertions.assertEqualsExample;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    StudentService studentService = new StudentService();

    @Test
    public void getStudentsByIdTest(){
         Student student = new Student(1,"Santhose");

         studentService.addStudents(student);

         Student studentOne = studentService.getStudentById(1);

         // assertEquals(1,studentOne.getId());

         // assertEquals("Santhose",studentOne.getStudentName());

         // assertEquals(student,studentOne);

         // assertEquals(1,studentOne.getId(),"Student Id is incorrect...");

         assertEquals("Hayagreevan",studentOne.getStudentName(),()->"Student name is incorrect");

    }
}