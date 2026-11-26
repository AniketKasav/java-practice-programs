//find tge first number greater than 100

import java.util.*;
import java.util.stream.*;


public class Ass4{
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
		
		Optional<Integer>result=s.filter(val->val>target).findFirst();
		
		Integer ans=result.isPresent()?result.get():-1;
		
		System.out.printf("The number greaeter than %d : %d",target,ans);
		
		
	}
}