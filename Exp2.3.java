import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.io.*;

// ===== Part a: Sorting Employee Objects Using Lambda Expressions =====
class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " | Age: " + age + " | Salary: " + salary;
    }
}

class PartA {
    public static void run() {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("John", 28, 55000),
            new Employee("Alice", 24, 60000),
            new Employee("Bob", 32, 50000),
            new Employee("David", 29, 75000)
        ));

        System.out.println("\nOriginal Employee List:");
        employees.forEach(System.out::println);

        // Sort by Name (Alphabetically)
        employees.sort((e1, e2) -> e1.name.compareToIgnoreCase(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);

        // Sort by Age (Ascending)
        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        System.out.println("\nSorted by Age:");
        employees.forEach(System.out::println);

        // Sort by Salary (Descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\nSorted by Salary (Descending):");
        employees.forEach(System.out::println);
    }
}

// ===== Part b: Filtering and Sorting Students Using Streams =====
class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " | Marks: " + marks;
    }
}

class PartB {
    public static void run() {
        List<Student> students = new ArrayList<>(Arrays.asList(
            new Student("Ravi", 80),
            new Student("Priya", 70),
            new Student("Aman", 90),
            new Student("Neha", 65),
            new Student("Kiran", 85)
        ));

        System.out.println("\nAll Students:");
        students.forEach(System.out::println);

        System.out.println("\nStudents Scoring Above 75% (Sorted by Marks):");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name)
                .forEach(System.out::println);
    }
}

// ===== Part c: Stream Operations on Product Dataset =====
class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " | Price: " + price + " | Category: " + category;
    }
}

class PartC {
    public static void run() {
        List<Product> products = new ArrayList<>(Arrays.asList(
            new Product("Laptop", 80000, "Electronics"),
            new Product("Phone", 50000, "Electronics"),
            new Product("TV", 60000, "Electronics"),
            new Product("Shirt", 2000, "Clothing"),
            new Product("Jeans", 3000, "Clothing"),
            new Product("Blender", 2500, "Home Appliances"),
            new Product("Microwave", 7000, "Home Appliances")
        ));

        System.out.println("\nAll Products:");
        products.forEach(System.out::println);

        // Group by Category
        System.out.println("\nProducts Grouped by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ":");
            list.forEach(prod -> System.out.println("  " + prod));
        });

        // Find Most Expensive Product in Each Category
        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxByCategory.forEach((cat, prod) -> 
            System.out.println(cat + " -> " + prod.orElse(null))
        );

        // Calculate Average Price of All Products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }
}

// ===== Main Class =====
public class NimbusLambdaStream {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Nimbus Java Assignment (Lambda & Streams) =====");
            System.out.println("1. Part A: Sort Employees Using Lambda");
            System.out.println("2. Part B: Filter & Sort Students Using Streams");
            System.out.println("3. Part C: Stream Operations on Product Dataset");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> PartA.run();
                case 2 -> PartB.run();
                case 3 -> PartC.run();
                case 4 -> {
                    System.out.println("Program Terminated.");
                    return;
                }
                default -> System.out.println("Invalid option, try again!");
            }
        }
    }
}
