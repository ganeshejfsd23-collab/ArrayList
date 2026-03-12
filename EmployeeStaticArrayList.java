package com.company.Array;

import java.util.ArrayList;

class Employ {
	int id;
	String name;
	double salary;
	Employ(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	void displayDetails() {
		System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
	}
}
public class EmployeeStaticArrayList {
	public static void main(String[] args) {
		ArrayList<Employ> employees = new ArrayList<>(10); // fixed capacity

		employees.add(new Employ(301, "Ramesh", 35000));
		employees.add(new Employ(302, "Suresh", 30000));
		employees.add(new Employ(303, "Mahesh", 28000));
		employees.add(new Employ(304, "Rajesh", 40000));
		employees.add(new Employ(305, "Naresh", 25000));
		employees.add(new Employ(306, "Lokesh", 32000));
		employees.add(new Employ(307, "Ganesh", 45000));
		employees.add(new Employ(308, "Dinesh", 27000));
		employees.add(new Employ(309, "Prakash", 38000));
		employees.add(new Employ(310, "Vignesh", 36000));

		System.out.println("Employees (Static ArrayList):");
		for (Employ emp : employees) {
			emp.displayDetails();
		}
	}
}