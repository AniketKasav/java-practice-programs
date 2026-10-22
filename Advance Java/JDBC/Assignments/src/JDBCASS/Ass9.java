//Assignment 9: Display Employees with Department Names
//Tables: employees, departments
//Description: Retrieve employee information along with the department name in which each employee works.
//Expected behavior:
//Display employee ID, employee name, salary, and department name.
//Use an INNER JOIN between employees and departments.
//Sort the results by department name and employee name.


package JDBCASS;
import java.sql.*;
public class Ass9 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database connected successfully");
			
			PreparedStatement pstmt=conn.prepareStatement("select employee_id,employee_name,salary,department_name from employees inner join departments on employees.department_id=departments.department_id");
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt("employee_id")+"\t"+rs.getString("employee_name")+"\t"+rs.getInt("salary")+"\t"+rs.getString("department_name"));
			}
			
			
			
		}else {
			System.out.println("Database is not connected ");
		}
		
		
		
	}

}
