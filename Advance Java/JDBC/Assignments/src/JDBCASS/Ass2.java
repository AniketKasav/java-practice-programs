//Assignment 2: Update Employee Salary
//Table: employees
//Description: Increase or change the salary of an employee based on the employee ID entered by the user.
//Expected behavior:
//Accept employee ID and new salary.
//Update only the employee matching the specified ID.
//Display the number of affected rows.
//Handle the case where the employee ID does not exist.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass2{
	public static void main(String[] args) throws Exception{
		
		com.mysql.cj.jdbc.Driver d = new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Connection successful..");
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter id and updated salary ");
			int emp_id=sc.nextInt();
			int emp_salary=sc.nextInt();
			PreparedStatement pstmt=conn.prepareStatement("update employees set salary=? where employee_id=?");
			pstmt.setInt(1,emp_salary);
			pstmt.setInt(2, emp_id);
			
			int val=pstmt.executeUpdate();
			if(val>0) {
				System.out.println("record updated successfully ");
			}else {
				System.out.println("Record not updated");
			}
			
		}else {
			System.out.println("Connection is not successful");
		}
		
		conn.close();	
	}
	
}
