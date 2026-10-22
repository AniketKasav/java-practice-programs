//Assignments 6–8 · Practice filtering, sorting, and retrieving records.
//Assignment 6: Display Employees in Salary Order
//Table: employees
//Description: Retrieve all employees and display their details in descending order of salary.
//Expected behavior:
//Display employee ID, name, email, salary, and department ID.
//Show the highest-paid employee first.
//Allow the user to enter a minimum salary to filter the results.
//Use ORDER BY to sort the results.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass6 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		PreparedStatement pstmt=conn.prepareStatement("select * from employees where salary>? order by salary desc");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the minmum salary :");
		int minsalary=sc.nextInt();
		
		pstmt.setInt(1,minsalary);
		
		ResultSet rs=pstmt.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt("employee_id")+"\t"+rs.getString("Employee_name")+"\t"+rs.getString("email")+"\t\t"+rs.getInt("salary")+"\t"+rs.getInt("department_id"));
		}
	}

}
