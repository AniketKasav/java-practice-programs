////Assignment 4: Insert a New Department
////Table: departments
////Description: Create a program that inserts a new department using a department name and location provided by the user.
//Expected behavior:
//Accept department name and location.
//Insert the department into the database.
//Display the generated department ID if available.
//Handle database errors appropriately.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass4 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database connected successfully ");
			
			PreparedStatement pstmt=conn.prepareStatement("insert into departments (department_name,location) values(?,?)");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Department name and Department location ");
			String dept_name=sc.nextLine();
			String dept_location=sc.nextLine();
			
			pstmt.setString(1, dept_name);
			pstmt.setString(2, dept_location);
			
			int val=pstmt.executeUpdate();
			if(val>0) {
				System.out.println("Department added successfully ");
			}else {
				System.out.println("Department is not get added ");
			}
			
			
		}else {
			System.out.println("Database is not connected ");
		}
		
	}

}
