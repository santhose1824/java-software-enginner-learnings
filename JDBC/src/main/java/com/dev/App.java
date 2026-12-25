    package com.dev;

    import com.dev.jdbc.connection.DatabaseConnection;
    import com.dev.jdbc.dao.StudentDAO;
    import com.dev.jdbc.model.Student;

    import java.sql.Connection;
    import java.util.Scanner;


    public class App
    {
        public static void main( String[] args )
        {
                Scanner scanner = new Scanner(System.in);
                System.out.println("Student Management System");
                int choice;
                do{
                    System.out.println("Enter Your Choice : "  );
                    choice = scanner.nextInt();
                    switch (choice) {
                        case 1 -> addStudent(scanner);
                        case 2 -> updateStudent(scanner);
                        case 3 -> deleteStudent(scanner);
                        case 4 -> getStudentById(scanner);
                        case 5 -> getStudentByDepartment(scanner);
                        case 6 -> getStudentByAge(scanner);
                        case 7 -> getAllStudents();
                        default -> System.out.println("Exit");
                    }
                }while (choice <= 7);
        }

        public static void addStudent(Scanner scanner){
            System.out.println("Add Student");
            StudentDAO  studentDAO = new StudentDAO();

            System.out.println("Enter Student Name : ");
            String studentName = scanner.next();

            System.out.println("Enter Student Email ID :");
            String studentEmail = scanner.next();

            System.out.println("Enter Student Department : ");
            String studentDepartment = scanner.next();

            System.out.println("Enter Student Age : ");
            int studentAge = scanner.nextInt();

            Student student = new Student(
                    studentName,
                    studentEmail,
                    studentDepartment,
                    studentAge
            );

            studentDAO.addStudent(student);

        }

        public static void getStudentById(Scanner scanner){
            System.out.println("Enter Student ID : ");
            int id = scanner.nextInt();

            StudentDAO studentDAO = new StudentDAO();
            studentDAO.getStudentById(id);
        }

        public static void getStudentByDepartment(Scanner scanner){
            System.out.println("Enter Student Department : ");
            String studentDepartment = scanner.next();
            StudentDAO studentDAO = new StudentDAO();
            studentDAO.getStudentByDepartment(studentDepartment);
        }

        public static void getStudentByAge(Scanner scanner){
            System.out.println("Enter Student Age : ");
            int studentAge = scanner.nextInt();
            StudentDAO studentDAO = new StudentDAO();
            studentDAO.getStudentByAge(studentAge);
        }

        public static void getAllStudents(){
            StudentDAO studentDAO = new StudentDAO();
            studentDAO.getAllStudents();
        }

        public static void updateStudent(Scanner scanner){
            System.out.println("Enter student id : ");
            int id = scanner.nextInt();
            System.out.println("Enter student department : ");
            String department = scanner.next();
            System.out.println("Enter student age : ");
            int age = scanner.nextInt();

            StudentDAO studentDAO = new StudentDAO();
            studentDAO.updateStudent(id,department,age);
        }

        public static void deleteStudent(Scanner scanner){
            System.out.println("Enter student Id : ");
            int id =  scanner.nextInt();

            StudentDAO studentDAO = new StudentDAO();
            studentDAO.deleteStudent(id);
        }

    }
