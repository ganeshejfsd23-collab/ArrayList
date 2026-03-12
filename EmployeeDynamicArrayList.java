package com.company.Array;

import java.util.ArrayList;

class Employs {
    int id;
    String name;
    double salary;

    Employs(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeDynamicArrayList {
    public static void main(String[] args) {
        ArrayList<Employs> employees = new ArrayList<>();

        // Add employees dynamically (loop or user input)
        for (int i = 0; i < 10; i++) {
            employees.add(new Employs(400 + i, "Emp" + (i+1), 25000 + (i * 1500)));
        }

        System.out.println("Employees (Dynamic ArrayList):");
        for (Employs emp : employees) {
            emp.displayDetails();
        }
    }
}