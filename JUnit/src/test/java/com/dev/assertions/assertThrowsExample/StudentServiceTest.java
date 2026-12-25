package com.dev.assertions.assertThrowsExample;

import com.dev.exceptions.StudentNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    StudentService studentService = new StudentService();

    @Test
    public void getStudentByNameTest(){

        studentService.addStudents(new Student(1,"Santhose"));

       /*
           assertThrows(StudentNotFoundException.class,()-> {
                studentService.getStudentByName("Hayagreevan");
            });

        */

        /*
            assertThrows(

                    StudentNotFoundException.class,()-> {
                    studentService.getStudentByName("Santhose");
                    },
                    "StudentNotFoundException should have been thrown but it wasn't ."
            );
        */

        assertThrows(
                StudentNotFoundException.class,
                ()-> {
                    studentService.getStudentByName("Santhose");
                },
                ()->"StudentNotFoundException should have been thrown"
        );
    }

}