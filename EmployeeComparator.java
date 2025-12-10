package com.codegnan.collections;

import java.util.Comparator;

public class EmployeeComparator implements Comparator<Employee> {

	@Override
	public int compare(Employee e1, Employee e2) {
		
		
		
		//for id                                          
		//return Integer.compare(e1.getId(),e2.getId() );  // (-) for reverse  custrom
		//for name
		//return e1.getEname().compareTo(e2.getEname());        //(-) for reverse  custrom
		//for salary
		//return Double.compare(e1.getEsalary(),e2.getEsalary());   //(-) for reverse custrom
		//for address
		return e1.getEaddres().compareTo(e2.getEaddres());     //(-) for reverse custrom
		
	}

}
