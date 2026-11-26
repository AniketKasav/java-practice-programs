//sort the numbers in descending order 

import java.util.*;
import java.util.stream.*;

public class Ass7{
	public static void main(String[] args){
		ArrayList<Integer> list= new ArrayList<>(List.of(15,45,10,60,30,20));
		
		List<Integer> list2=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		list2.forEach(val->System.out.println(val));
		
	}
}