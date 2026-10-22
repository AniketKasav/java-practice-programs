//Assignment 1: Insert a New Employee
//Table: employees
//Description: Develop a JDBC operation to insert a new employee into the database. 
//Accept the employee name, email, salary, department ID, joining date, and city as input values.
//Expected behavior:
//Accept employee details from the user.
//Use a parameterized INSERT statement.
//Display a message indicating whether the employee was inserted successfully.
//Handle invalid department IDs and duplicate email addresses appropriately.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass1 {

	public static void main(String[] args) throws Exception{
		com.mysql.cj.jdbc.Driver d = new com.mysql.cj.jdbc.Driver(); 
		DriverManager.registerDriver(d);
		
		Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		if(conn!=null) {
			System.out.println("database connected successfully ...");
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter employee name ");
			String name=sc.nextLine();
			System.out.println("Enter employee email ");
			String email=sc.nextLine();
			System.out.println("Enter employee city ");
			String city=sc.nextLine();
			System.out.println("Enter employee joining date (YYYY-MM-DD)");
			String join_date=sc.nextLine();
			System.out.println("Enter employee salary ");
			String salary=sc.nextLine();
			System.out.println("Enter employee department id ");
			String dept_id=sc.nextLine();
			
			Statement stmt=conn.createStatement();
			int val=stmt.executeUpdate("insert into employees values(Null,'"+name+"','"+email+"',"+salary+","+dept_id+",'"+join_date+"','"+city+"')");
			if(val>0) {
				System.out.println("record inserted.. ");
			}else {
				System.out.println("record is not inserted");
			}
		}else {
			System.out.println("database not conncted");
		}
		
		conn.close();

	}

}
