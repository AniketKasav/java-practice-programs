/*Assignment 19: Find the Top 3 Highest-Paid Employees
Description:
Create an Employee class with employee ID, employee name, department, and salary.
Find the top three highest-paid employees using the Stream API.
Requirements:
•	Use sorted().
•	Use Comparator.comparing().
•	Use limit().
•	Sort salary in descending order.
•	Display only the top three employees.
Input:
ID	Name	Department	Salary
101	Amit	IT	45000
102	Rahul	HR	30000
103	Sneha	IT	80000
104	Priya	Finance	60000
105	Vikas	IT	90000
106	Neha	HR	55000
Expected Output:
ID	Name	Department	Salary
105	Vikas	IT	90000
103	Sneha	IT	80000
104	Priya	Finance	60000   */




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

public class Ass19{
	public static void main(String[] args){
			
		ArrayList<Employee> list=new ArrayList<>(List.of(
							new Employee(101,"Amit","IT",45000),
							new Employee(102,"Rahul","HR",30000),
							new Employee(103,"Sneha","IT",80000),
							new Employee(104,"Priya","Finance",60000),
							new Employee(105,"Vikas","IT",90000),
							new Employee(106,"Neha","HR",55000)));
							
		List<Employee> list2=list.stream().sorted(Comparator.comparing((Employee obj)->obj.salary).reversed()).limit(3).collect(Collectors.toList());
		
		list2.forEach(o->System.out.println(o.id+"  "+o.name+"  "+o.dept+"  "+o.salary));
	}
}






