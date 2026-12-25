package com.dev.assertions.assertArrayEqualsExample;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentService();
        Student student = new Student(1,"Santhose","AI & DS");
        Student student2 = new Student(2,"Hayagreevan","ECE");
        Student student3 = new Student(3,"Unknown","AI & DS");

        studentService.addStudents(student);
        studentService.addStudents(student2);
        studentService.addStudents(student3);
    }

    @AfterEach
    void tearDown() {
        studentService = null;
    }


    @Test
    void getStudentNamesByDepartmentTest() {
        List<String> studentsName = studentService.getStudentNamesByDepartment("AI & DS");
        List<String> expected = new ArrayList<>(Arrays.asList("Santhose","Unknown"));

        // assertArrayEquals(expected.toArray(),studentsName.toArray());

        // assertArrayEquals(expected.toArray(), studentsName.toArray(),"Students list is not same");

        assertArrayEquals(expected.toArray(), studentsName.toArray(),()->"Students list not same");
    }

    @Test
    void getStudentIdByDepartmentTest() {
        List<Integer> studentsId = studentService.getStudentIdByDepartment("AI & DS");
        List<Integer> expected = new ArrayList<>(Arrays.asList(1,3));

        // assertArrayEquals(expected.toArray(), studentsId.toArray());

        // assertArrayEquals(expected.toArray(), studentsId.toArray(),"Students list not same");

        assertArrayEquals(expected.toArray(),  studentsId.toArray(),()->"Students list not same");
    }
}