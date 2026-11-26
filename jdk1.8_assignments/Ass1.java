//find even the number using stream api

import java.util.stream.*;
import java.util.function.*;
import java.util.*;


public class Ass1{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number of elements");
		int n=sc.nextInt();
		
		ArrayList<Integer> list=new ArrayList<>();
		
		System.out.println("Enter the elements one by one :");
		for(int i=0;i<n;i++){
			list.add(sc.nextInt());
		}
		
		//ArrayList<Integer> list=new ArrayList<>(List.of(10,15,20,25,30,35,40,45));
		
		/*Stream<Integer> s=list.stream();
		
		Stream<Integer> s2=s.filter((val)-> val%2==0);
		
		List<Integer> list2=s2.collect(Collectors.toList());
		
		list2.forEach(n->System.out.println(n));*/
		
		System.out.println("Result :")
		list.stream().filter((val)-> val%2==0).collect(Collectors.toList()).forEach(data->System.out.println(data));
		
	}
}