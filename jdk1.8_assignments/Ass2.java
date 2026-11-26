//find the number greater than the given number 

import java.util.*;
import java.util.stream.*;
import java.util.function.*;


public class Ass2{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number of elements");
		int n=sc.nextInt();
		
		ArrayList<Integer> list=new ArrayList<>();
		
		System.out.println("Enter the elements one by one :");
		for(int i=0;i<n;i++){
			list.add(sc.nextInt());
		}
		
		System.out.println("Enter the target element : ");
		int target=sc.nextInt();
		
		Stream<Integer> s=list.stream();
		
		List<Integer> list2=s.filter((val)->val>target).collect(Collectors.toList());
		
		System.out.printf("Elements greater than %d is : ",target);
		list2.forEach(data->System.out.print(data+"  "));
		
		
	}
}