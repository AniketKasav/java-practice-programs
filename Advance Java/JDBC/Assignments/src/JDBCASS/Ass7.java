//Assignment 7: Search Employees by City
//Table: employees
//Description: Retrieve employees belonging to a city entered by the user and display them in alphabetical order by employee name.
//Expected behavior:
//Accept a city name as input.
//Filter employees using a parameterized condition.
//Sort the matching records by employee name.
//Display a suitable message when no employees match.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass7 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database connected successfully ");
			
			PreparedStatement pstmt=conn.prepareStatement("select * from employees where city=? order by employee_name");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the city name : ");
			String city=sc.nextLine();
			
			pstmt.setString(1, city);
			
			ResultSet rs=pstmt.executeQuery();
			
			if(rs.next()) {
				System.out.println(rs.getString("employee_name")+"\t"+rs.getString("city"));
				while(rs.next()) {
					System.out.println(rs.getString("employee_name")+"\t"+rs.getString("city"));
				}
			}else {
				System.out.println("city not found in database");
			}
			
			
		}else {
			System.out.println("Database is not connected ");
		}
		
	}

}
