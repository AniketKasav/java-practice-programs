/*Assignment 13: Remove Null Values from a List
Description:
Create a list of employee names containing some null values. Remove all null elements using the Stream API.
Requirements:
•	Use filter().
•	Remove null values.
•	Collect valid employee names.
Input:
["Amit", null, "Rahul", "Sneha", null, "Priya"]
Expected Output:
["Amit", "Rahul", "Sneha", "Priya"] */


import java.util.*;
import java.util.stream.*;

public class Ass13{
	public static void main(String[] args){
		
		ArrayList<String> list=new ArrayList<>(Arrays.asList("Amit", null, "Rahul", "Sneha", null, "Priya"));
		
		List<String> list2=list.stream().filter(str->str!=null).collect(Collectors.toList());
		
		System.out.println(list2);
		
		
	}
}
