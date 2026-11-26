/*Assignment 12: Remove Duplicate Elements
Description:
Create a list containing duplicate numbers and remove all duplicate occurrences while retaining only distinct values.
Requirements:
•	Use distinct().
•	Preserve the encounter order.
•	Collect the result into a new list.
Input:
[10, 20, 10, 30, 20, 40, 50, 30]
Expected Output:
[10, 20, 30, 40, 50]   */

import java.util.*;
import java.util.stream.*;

public class Ass12{
	public static void main(String[] args){
		
		ArrayList<Integer> list=new ArrayList<>(List.of(10,20,10,30,20,40,50,30));
		
		List<Integer> list2=list.stream().distinct().collect(Collectors.toList());
		
		System.out.println(list2);
		
	}
}
