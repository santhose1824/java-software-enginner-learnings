package terminalOperations.groupByAndParitionHelperClass;

import java.util.UUID;

public class Employee {
    private UUID id;
    private String name;
    private String department;
    private double salary;

    public Employee( String name, String department, double salary) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.department = department;
        this.salary = salary;
    }


    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
