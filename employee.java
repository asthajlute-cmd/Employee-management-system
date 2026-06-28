import java.util.ArrayList;
import java.util.Scanner;

// Define the Employee class
class Employee {
    int id;
    String name;
    double salary;

    // Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee details easily
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Salary: " + String.format("%.2f", salary);
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Check if input is a valid integer to prevent crashes
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); // Clear the invalid input
                continue;
            }
            
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int addId = scanner.nextInt();
                    scanner.nextLine(); // Consume the leftover newline

                    System.out.print("Enter Employee Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Employee Salary: ");
                    double salary = scanner.nextDouble();

                    employees.add(new Employee(addId, name, salary));
                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {
                        System.out.println("\n--- Employee Records ---");
                        for (Employee emp : employees) {
                            System.out.println(emp.toString());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = scanner.nextInt();
                    boolean foundForSearch = false;

                    for (Employee emp : employees) {
                        if (emp.id == searchId) {
                            System.out.println("\n--- Employee Found ---");
                            System.out.println(emp.toString());
                            foundForSearch = true;
                            break;
                        }
                    }

                    if (!foundForSearch) {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); // Consume the leftover newline
                    boolean foundForUpdate = false;

                    for (Employee emp : employees) {
                        if (emp.id == updateId) {
                            System.out.print("Enter New Name: ");
                            emp.name = scanner.nextLine();

                            System.out.print("Enter New Salary: ");
                            emp.salary = scanner.nextDouble();

                            System.out.println("Employee Updated Successfully!");
                            foundForUpdate = true;
                            break;
                        }
                    }

                    if (!foundForUpdate) {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = scanner.nextInt();
                    boolean foundForDelete = false;

                    for (int i = 0; i < employees.size(); i++) {
                        if (employees.get(i).id == deleteId) {
                            employees.remove(i); // ArrayList handles the shifting automatically
                            System.out.println("Employee Deleted Successfully!");
                            foundForDelete = true;
                            break;
                        }
                    }

                    if (!foundForDelete) {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank You! Exiting program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Please enter a number between 1 and 6.");
            }
        }
    }
}