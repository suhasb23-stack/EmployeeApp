package com.msedcl.main;

import com.msedcl.main.domain.Employee;

public class EmployeeMain {
public static void main(String[] args) {
	Employee e1=new Employee("Suhas","IT");
	Employee e2=new Employee("Mahesh","IT");
	System.out.println("Employee: "+e1.getName()+" belongs to dept: "+e1.getDept());
	System.out.println("Employee: "+e2.getName()+" belongs to dept: "+e2.getDept());
	//Pushing comment
}
}
