//Assignment 15: Find Departments with High Average Salaries
//Tables: employees, departments
//Description: Calculate the average salary for each department and 
//display only departments whose average salary is greater than an amount entered by the user.
//Expected behavior:
//Accept a minimum average salary as input.
//Calculate average salary using AVG().
//Group employees by department.
//Use HAVING to filter groups based on average salary.
//Display department name and average salary.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass15 {

	public static void main(String[] args) throws SQLException{
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database is conncted ");
			
			PreparedStatement pstmt=conn.prepareStatement(" select d.department_name,avg(e.salary) as avg_salary from departments d inner join "
					+ "employees e on d.department_id=e.department_id group by d.department_id,d.department_name having avg(e.salary)>?");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the salary : ");
			int sal=sc.nextInt();
			pstmt.setInt(1, sal);
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getString(1)+"\t"+rs.getInt(2));
			}
			
			
		}else {
			System.out.println("Database is not connected ");
		}

	}

}
