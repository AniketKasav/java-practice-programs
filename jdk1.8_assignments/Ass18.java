/*Assignment 18: Find Maximum and Minimum Numbers
Description:
Create a list of integers and identify the maximum and minimum values.
Requirements:
•	Use max().
•	Use min().
•	Handle the result using Optional.
Input:
[45, 12, 89, 34, 67, 10, 100]
Expected Output:
Maximum Number: 100
Minimum Number: 10
Section 5: Advanced Stream API Assignments  */

import java.util.*;
import java.util.stream.*;

public class Ass18{
	public static void main(String[] args){
		
		ArrayList<Integer> list=new ArrayList<>(List.of(45,12,89,34,67,10,100));
		
		Optional<Integer> max=list.stream().max((a,b)->Integer.compare(a,b));
		Optional<Integer> min=list.stream().min((a,b)->Integer.compare(a,b));
		
		System.out.println("Maximum Number : "+max.get());
		System.out.println("Minimum Number : "+min.get());
		
	}
}
