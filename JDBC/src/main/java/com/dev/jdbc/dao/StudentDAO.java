package com.dev.jdbc.dao;

import com.dev.jdbc.connection.DatabaseConnection;
import com.dev.jdbc.model.Student;

import java.sql.*;

public class StudentDAO {


    public void addStudent(Student student) {
        String query = "INSERT INTO students"
                +"(student_name,email,department,age)"
                + "VALUES(?,?,?,?)";
        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = connection != null ? connection.prepareStatement(query) : null
        ){
            preparedStatement.setString(1, student.getStudentName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setString(3,student.getDepartment());
            preparedStatement.setInt(4,student.getAge());

            int rows = preparedStatement.executeUpdate();

            if(rows > 0){
                System.out.println("Student has been added successfully");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void getAllStudents(){
        String query = "SELECT * FROM students";
        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection != null ? connection.prepareStatement(query) : null;
                ResultSet resultSet = preparedStatement != null ? preparedStatement.executeQuery() : null;

        ){

            while(resultSet.next()){
                int id =  resultSet.getInt("id");
                String studentName = resultSet.getString("student_name");
                String email = resultSet.getString("email");
                String department = resultSet.getString("department");
                int age = resultSet.getInt("age");

                System.out.println("ID: " + id);
                System.out.println("Name: " + studentName);
                System.out.println("Email: " + email);
                System.out.println("Department: " + department);
                System.out.println("Age: " + age);

                System.out.println("----------------------");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void getStudentById(int id){
        String query = "SELECT * FROM students WHERE id = ?";

        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection != null ? connection.prepareStatement(query) : null;

        ){
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement != null ? preparedStatement.executeQuery() : null;
            while(resultSet.next()){
                int studentId =  resultSet.getInt("id");
                String studentName = resultSet.getString("student_name");
                String email = resultSet.getString("email");
                String department = resultSet.getString("department");
                int age = resultSet.getInt("age");

                System.out.println("ID: " + studentId);
                System.out.println("Name: " + studentName);
                System.out.println("Email: " + email);
                System.out.println("Department: " + department);
                System.out.println("Age: " + age);

                System.out.println("----------------------");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void getStudentByDepartment(String department){
        String query = "SELECT * FROM students WHERE department = ?";

        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection != null ? connection.prepareStatement(query) : null;

        ){
            preparedStatement.setString(1,department);
            ResultSet resultSet = preparedStatement != null ? preparedStatement.executeQuery() : null;
            while(resultSet.next()){
                int studentId =  resultSet.getInt("id");
                String studentName = resultSet.getString("student_name");
                String email = resultSet.getString("email");
                String studentDepartment = resultSet.getString("department");
                int age = resultSet.getInt("age");

                System.out.println("ID: " + studentId);
                System.out.println("Name: " + studentName);
                System.out.println("Email: " + email);
                System.out.println("Department: " + studentDepartment);
                System.out.println("Age: " + age);

                System.out.println("----------------------");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void getStudentByAge(int age){
        String query = "SELECT * FROM students WHERE age = ?";

        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection != null ? connection.prepareStatement(query) : null;

        ){
            preparedStatement.setInt(1,age);
            ResultSet resultSet = preparedStatement != null ? preparedStatement.executeQuery() : null;
            while(resultSet.next()){
                int studentId =  resultSet.getInt("id");
                String studentName = resultSet.getString("student_name");
                String email = resultSet.getString("email");
                String studentDepartment = resultSet.getString("department");
                int studentAge = resultSet.getInt("age");

                System.out.println("ID: " + studentId);
                System.out.println("Name: " + studentName);
                System.out.println("Email: " + email);
                System.out.println("Department: " + studentDepartment);
                System.out.println("Age: " + studentAge);

                System.out.println("----------------------");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void updateStudent(int id , String department , int age) {
        String query = "UPDATE students\n" +
                "SET department = ?, age = ?\n" +
                "WHERE id = ?;";
        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = connection != null ? connection.prepareStatement(query) : null
        ){
            preparedStatement.setString(1, department);
            preparedStatement.setInt(2,age);
            preparedStatement.setInt(3,id);

            int rows = preparedStatement.executeUpdate();

            if(rows > 0){
                System.out.println("Student has been added successfully");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void deleteStudent(int id ){
        String query = "DELETE FROM students WHERE id = ?;";
        try  (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ){
            preparedStatement.setInt(1,id);
            int rows = preparedStatement.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
