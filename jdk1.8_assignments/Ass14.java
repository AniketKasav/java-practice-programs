/*Assignment 14: Remove Names Starting with a Specific Character
Description:
Create a list of employee names and remove all names starting with the character 'A'.
Requirements:
•	Use filter().
•	Use startsWith().
•	Generate a new list excluding names starting with A.
Input:
["Amit", "Rahul", "Ankit", "Sneha", "Ajay", "Priya"]
Expected Output:
["Rahul", "Sneha", "Priya"]   */

import java.util.*;
import java.util.stream.*;

public class Ass14{
	public static void main(String[] args){
		
		ArrayList<String> list=new ArrayList<>(Arrays.asList("Amit", "Rahul", "Ankit", "Sneha", "Ajay", "Priya"));
		
		List<String> list2=list.stream().filter(str->!str.startsWith("A")).collect(Collectors.toList());
		
		System.out.println(list2);
		
		
		
	}
}
