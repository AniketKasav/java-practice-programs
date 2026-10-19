package DemoJDBC;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;

import java.sql.Statement;
import java.util.Scanner;
public class Jdbc {

	public static void main(String[] args) throws Exception{
		
		//com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		//DriverManager.registerDriver(d);
		//System.out.println("Driver Register Successfully...");
		Connection  cnn= DriverManager.getConnection("jdbc:mysql://localhost:3307/anni","root","root");
		if(cnn!=null) {
			System.out.println("Connect is Sucessful ...");
			Scanner sc=new Scanner(System.in);
			Statement stmt= cnn.createStatement();
			System.out.println("Enter id  and name to update the name of employee");
			int empid=sc.nextInt();
			sc.nextLine();
			String empname=sc.nextLine();
			//int empsal=sc.nextInt();
			
			int value= stmt.executeUpdate("update employee set name='"+empname+"' where id="+empid+"");
			if(value>0) {
				System.out.println("Record updated successfully...");
			}else {
				System.out.println("Record is not updated ...");
			}
		}else {
			System.out.println("Connect is Successfully ...");
		}
		
		
		
	}

}
