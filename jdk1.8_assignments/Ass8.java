//sort the employee name alphabhetically 

import java.util.*;
import java.util.stream.*;

public class Ass8{
	public static void main(String[] args){
		
		ArrayList<String> list=new ArrayList<>(List.of("Vikas","Priya","Rahul","Sneha","Amit"));
		
		List<String> list2=list.stream().sorted().collect(Collectors.toList());
		
		System.out.println(list2);
		
		
		
	}
}