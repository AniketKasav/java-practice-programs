//sort the numbers in ascending order

import java.util.*;
import java.util.stream.*;

public class Ass6{
	public static void main(String[] args){
		
		ArrayList<Integer> list=new ArrayList<>(List.of(50,10,40,20,30));
		
		List<Integer> list2=list.stream().sorted().collect(Collectors.toList());
		
		list2.forEach(val->System.out.println(val));
		
	}
}