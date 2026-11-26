/*Assignment 11: Remove All Even Numbers
Description:
Create a list of integers and generate a new list containing only odd numbers. 
This effectively removes all even numbers from the resulting list.
Requirements:
•	Use filter().
•	Exclude even numbers.
•	Store the result in a new list.
Input:
[10, 15, 20, 25, 30, 35, 40, 45]
Expected Output:
[15, 25, 35, 45]   */

import java.util.*;
import java.util.stream.*;

public class Ass1{
	public static void main(String[] args){
		
		ArrayList<Integer> list=new ArrayList<>(List.of(10,15,20,25,30,35,40,45));
		
		List<Integer>list2=list.stream().filter(val->val%2==0).collect(Collectors.toList());
		
		System.out.println(list2);
		
	}
}
