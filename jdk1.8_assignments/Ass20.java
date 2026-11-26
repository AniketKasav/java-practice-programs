/*Assignment 20: Group Employees Based on Department
Description:
Create an Employee class containing employee ID, name, department, and salary.
Group employees based on their department using the Stream API.
Requirements:
•	Use Collectors.groupingBy().
•	Group employees department-wise.
•	Display all employees under their respective departments.
Input:
ID	Name	Department	Salary
101	Amit	IT	45000
102	Rahul	HR	30000
103	Sneha	IT	60000
104	Priya	Finance	40000
105	Vikas	HR	50000
106	Neha	IT	70000
Expected Output:
IT Department:
Amit - 45000
Sneha - 60000
Neha - 70000

HR Department:
Rahul - 30000
Vikas - 50000

Finance Department:  
Priya - 40000                  */


import java.util.*;
import java.util.stream.*;

class Employee{
	
	int id;
	String name;
	String dept;
	int salary;
	
	Employee(int id,String name,String dept,int salary){
		this.id=id;
		this.name=name;
		this.dept=dept;
		this.salary=salary;
	}
}

public class Ass20{
	public static void main(String[] args){
			
		ArrayList<Employee> list=new ArrayList<>(List.of(
							new Employee(101,"Amit","IT",45000),
							new Employee(102,"Rahul","HR",30000),
							new Employee(103,"Sneha","IT",80000),
							new Employee(104,"Priya","Finance",60000),
							new Employee(105,"Vikas","IT",90000),
							new Employee(106,"Neha","HR",55000)));
							
		Map<String,List<Employee>> m=list.stream().collect(Collectors.groupingBy(obj->obj.dept));
		
		m.forEach((dept,empList)->{
			System.out.println("Department: "+dept);
		    empList.forEach(e->System.out.println(e.id+"  "+e.name+"  "+e.dept+"  "+e.salary));
			System.out.println();
			});
	}
}







