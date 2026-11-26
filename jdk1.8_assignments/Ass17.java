/*Assignment 17: Calculate the Sum of All Numbers
Description:
Create a list of integers and calculate the sum of all elements using the Stream API.
Requirements:
•	Use mapToInt().
•	Use sum().
•	Display the total sum.
Input:
[10, 20, 30, 40, 50]
Expected Output:
Total Sum: 150    */


import java.util.*;
import java.util.stream.*;

public class Ass17{
	public static void main(String[] x){
		
		ArrayList<Integer> list=new ArrayList<>(List.of(10,20,30,40,50));
		
		int result=list.stream().mapToInt(val->val).sum();
		
		System.out.println("Sum is : "+result);
		
		
	}
}