package com.mixquestions;

public class EmployeeSalary_Called {
	public static void main(String[] args) {
		EmployeeSalary e = new EmployeeSalary("Swaraj", 40000);

		e.increment();
		System.out.println("Final Salary: " + e.getSalary());
	}
}
