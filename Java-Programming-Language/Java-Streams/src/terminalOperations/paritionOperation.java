package terminalOperations;

import terminalOperations.groupByAndParitionHelperClass.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class paritionOperation {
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

        Map<Boolean, List<Employee>> result = employeeList.stream()
                .collect(Collectors.partitioningBy(e -> e.getDepartment().equals("Development")));

        for (Map.Entry<Boolean, List<Employee>> entry : result.entrySet()) {
            if(entry.getKey() == true) {
                System.out.println("Total no of developers: " + entry.getValue().size());
                for (Employee employee : entry.getValue()) {
                    System.out.println(employee);
                }
            }
        }
    }
}
