package terminalOperations;

import terminalOperations.groupByAndParitionHelperClass.Employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class groupByOperation {
    public static void main(String[] args) {
        List<Employee> employeeList = Arrays.asList(
                new Employee("Santhose", "Development", 45000.45),
                new Employee("Priya", "Testing", 38000.50),
                new Employee("Arun", "Development", 52000.75),
                new Employee("Divya", "HR", 34000.00),
                new Employee("Karthik", "Finance", 48000.25),
                new Employee("Meena", "Testing", 41000.80),
                new Employee("Rahul", "Development", 60000.60),
                new Employee("Sneha", "HR", 36500.40),
                new Employee("Vijay", "Finance", 55000.90),
                new Employee("Lakshmi", "Support", 30000.35)
        );


        Map<String, List<Employee>> bySalary = employeeList.stream()
                .collect(Collectors.groupingBy(e -> {
                    if (e.getSalary() < 35000) return "LOW";
                    else if (e.getSalary() < 50000) return "MEDIUM";
                    else return "HIGH";
                }));

        for (Map.Entry<String, List<Employee>> entry : bySalary.entrySet()) {
            System.out.println(entry.getKey());
            entry.getValue().forEach(System.out::println);
        }


    }
}
