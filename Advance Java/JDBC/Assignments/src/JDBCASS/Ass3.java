//Assignment 3: Delete an Employee
//Table: employees
//Description: Delete an employee using their employee ID.
//Expected behavior:
//Accept an employee ID as input.
//Delete the corresponding employee using PreparedStatement.
//Display whether a record was deleted.
//Consider foreign key relationships with employee_projects before deleting an employee.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass3 {

	public static void main(String[] args) throws SQLException{
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Datanase connected successfully ");
			
			PreparedStatement pstmt=conn.prepareStatement("Delete from employees where employee_id=?");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the employee id you want to delete");
			int emp_id=sc.nextInt();
			
			pstmt.setInt(1,emp_id);
			
			int val=pstmt.executeUpdate();
			
			if(val>0) {
				System.out.println("Employee deleted successfully");
			}else {
				System.out.println("Employee is not deleted ");
			}
			
			
		}else {
			System.out.println("Database is not connected ");
		}
		
		conn.close();
	}

}
