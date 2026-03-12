package com.company.Array;
class Employe {
    int id;
    String name;
    double salary;

    Employe(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeDynamicArray {
    public static void main(String[] args) {
        Employee[] employees = new Employee[5]; // start small
        int count = 0;
        // Add 10 employees dynamically
        for (int i = 0; i < 10; i++) {
            if (count == employees.length) {
                // Resize array (double capacity)
                Employee[] newArr = new Employee[employees.length * 2];
                System.arraycopy(employees, 0, newArr, 0, employees.length);
                employees = newArr;
            }
            employees[count++] = new Employee(200 + i, "Emp" + (i+1), 25000 + (i * 1000));
        }

        System.out.println("Employees (Dynamic Array):");
        for (int i = 0; i < count; i++) {
            employees[i].displayDetails();
        }
    }
}