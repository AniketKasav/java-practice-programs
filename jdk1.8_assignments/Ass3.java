//search for a speafic employee

import java.util.*;
import java.util.stream.*;



public class Ass3{
	public static void main(String[] args){
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number of employees");
		int n=sc.nextInt();
		sc.nextLine();
		ArrayList<String> list=new ArrayList<>();
		
		System.out.println("Enter the name one by one :");
		for(int i=0;i<n;i++){
			list.add(sc.next());
		}
		
		System.out.println("Enter the target : ");
		String target=sc.next();
		
		boolean result=list.stream().anyMatch(str->str.equals(target));
		
		System.out.printf("Employee %s found : %s",target,result);
	}
}