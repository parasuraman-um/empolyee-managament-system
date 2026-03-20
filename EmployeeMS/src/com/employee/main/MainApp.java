package com.employee.main;

import java.util.Scanner;

import dao.DepartmentDao;
import dao.EmployeeDao;


public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeDao emp=new EmployeeDao();
		DepartmentDao dept=new DepartmentDao();
		
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			System.out.println("=============Welcome to Employee MS==============");
			System.out.println("Enter your choice:");
			System.out.println("1.Insert Employee");
			System.out.println("2.Show All Employees");
			System.out.println("3.Update Employee");
			System.out.println("4.Delete Employee");
			System.out.println("5.Show All Departments");
			System.out.println("6.Exit");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1: emp.insertEmp();
			break;
			
			case 2: emp.getAllEmps();
			break;
			
			case 3:
				System.out.println("What you want to update: 1.Salary  2.Phone  3.Department");
			    int ch=sc.nextInt();
				emp.updateEmp(ch);
			break;
			
			case 4: 
				emp.deleteEmp();
			break;
			
			case 5: dept.getAllDept();
			break;
			
			case 6: System.exit(0);
			break;
			
			default: System.out.println("Your choice is wrong...!\nChoose 1 or 2 or 3 or 4 or 5 or 6");
			}
			
		}
	}

}
