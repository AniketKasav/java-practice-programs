//find the dublicate elements 
// craete a list containing duplicate integer.
// identify all distinct numbers that occurs more than once

import java.util.*;
import java.util.stream.*;

public class Ass5{
	public static void main(String[] args){
		
		ArrayList<Integer> list=new ArrayList<>(List.of(10,20,30,20,40,10,50,30,60));
		HashSet<Integer> set=new HashSet<>();
		
		list.stream().filter(val->!set.add(val)).distinct().sorted().forEach(data->System.out.println(data));
		
	}
}

