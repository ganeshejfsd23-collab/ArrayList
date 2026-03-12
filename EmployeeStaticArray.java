package com.company.Array;
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeStaticArray {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10]; // fixed size

        employees[0] = new Employee(101, "Ramesh", 35000);
        employees[1] = new Employee(102, "Suresh", 30000);
        employees[2] = new Employee(103, "Mahesh", 28000);
        employees[3] = new Employee(104, "Rajesh", 40000);
        employees[4] = new Employee(105, "Naresh", 25000);
        employees[5] = new Employee(106, "Lokesh", 32000);
        employees[6] = new Employee(107, "Ganesh", 45000);
        employees[7] = new Employee(108, "Dinesh", 27000);
        employees[8] = new Employee(109, "Prakash", 38000);
        employees[9] = new Employee(110, "Vignesh", 36000);

        System.out.println("Employees (Static Array):");
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}