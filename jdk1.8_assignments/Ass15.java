/*Assignment 15: Remove Employees Whose Salary Is Below 30,000
Description:
Create an Employee class containing employee ID, name, and salary. 
Generate a new employee list containing only employees whose salary is greater than or equal to 30,000.
Requirements:
•	Use filter().
•	Apply salary-based filtering.
•	Collect the eligible employees.
Input:
ID	Name	Salary
101	Amit	25000
102	Rahul	35000
103	Sneha	45000
104	Priya	20000
105	Vikas	50000
Expected Output:
ID	Name	Salary
102	Rahul	35000
103	Sneha	45000
105	Vikas	50000
Section 4: Mapping and Mathematical Operations
Assignment 16: Convert All Names into Uppercase
Description:
Create a list of employee names and convert all names into uppercase using the Stream API.
Requirements:
•	Use map().
•	Use toUpperCase().
•	Collect the converted names into a new list.
Input:
["amit", "rahul", "sneha", "priya"]
Expected Output:
["AMIT", "RAHUL", "SNEHA", "PRIYA"]   */

import java.util.*;
import java.util.stream.*;

class Employee{
	
	int id;
	String name;
	int salary;
	
	Employee(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
}

public class Ass15{
	public static void main(String[] args){
			
		ArrayList<Employee> list=new ArrayList<>(List.of(
							new Employee(101,"Amit",45000),
							new Employee(102,"Rahul",30000),
							new Employee(103,"Sneha",60000),
							new Employee(104,"Priya",40000)));
							
		List<Employee> list2=list.stream().filter(obj->obj.salary>30000).collect(Collectors.toList());
		
		list2.forEach(o->System.out.println(o.id+"  "+o.name+"  "+o.salary));
		
		
	}
}






