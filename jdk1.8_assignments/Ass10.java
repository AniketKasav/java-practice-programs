//Sort Employees Based on Name and Salary

//Create an Employee class and sort employees alphabetically by name. 
//If two employees have the same name, sort them based on salary in ascending order.
/*Requirements:
•	Use Comparator.comparing().
•	Use thenComparing().
•	Apply multiple sorting conditions. */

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

public class Ass10{
	public static void main(String[] args){
		ArrayList<Employee> list=new ArrayList<>(List.of(
							new Employee(101,"Amit",45000),
							new Employee(102,"Rahul",35000),
							new Employee(103,"Rahul",30000),
							new Employee(104,"Sneha",60000),
							new Employee(105,"Priya",40000)));
		
		List<Employee> list2=list.stream().sorted(Comparator.comparing((Employee obj)->obj.name)
								 .thenComparing(obj1->obj1.salary)).collect(Collectors.toList());
		
		list2.forEach(o->System.out.println(o.id+"  "+o.name+"  "+o.salary));
	}
}
