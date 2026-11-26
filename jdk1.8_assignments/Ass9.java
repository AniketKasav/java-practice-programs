//sort the employee based on salary

/*Description:
Create an Employee class containing employee ID, employee name, and salary.
Sort employees based on salary in ascending order.
Requirements:
•	Create an Employee class.
•	Store multiple Employee objects in an ArrayList.
•	Use sorted() and Comparator.comparing().
•	Sort employees based on salary.*/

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


public class Ass9{
	public static void main(String[] args){
		ArrayList<Employee> list=new ArrayList<>(List.of(
							new Employee(101,"Amit",45000),
							new Employee(102,"Rahul",30000),
							new Employee(103,"Sneha",60000),
							new Employee(104,"Priya",40000)));
							
		List<Employee> list2=list.stream().sorted(Comparator.comparing(obj->obj.salary)).toList();
		
		list2.forEach(o->System.out.println(o.id+"  "+o.name+"  "+o.salary));
	}
}
