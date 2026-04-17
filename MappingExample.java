import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

class Employee {
    String firstName;
    String lastName;
    double salary;

    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }
}

public class MappingExample {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("John", "Doe", 50000));
        employees.add(new Employee("Jane", "Smith", 60000));
        employees.add(new Employee("Mike", "Brown", 45000));

        // Lambda to format output
        Function<Employee, String> format =
                e -> "Name: [" + e.lastName + ", " + e.firstName + "] - Salary: $" + e.salary;

        // Method reference for salary
        Function<Employee, Double> getSalary = e -> e.salary;

        System.out.println("Employee Info:\n");

        for (Employee e : employees) {
            System.out.println(format.apply(e));
            System.out.println("Salary only: $" + getSalary.apply(e));
            System.out.println();
        }
    }
}
