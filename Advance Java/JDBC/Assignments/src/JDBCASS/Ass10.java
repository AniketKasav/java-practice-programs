//Assignment 10: Display All Departments and Their Employees
//Tables: departments, employees
//Description: Display every department, including departments that do not currently have employees.
//Expected behavior:
//Display department ID, department name, employee ID, and employee name.
//Use a LEFT JOIN.
//Show departments with no employees as well.
//Sort the results by department name.


package JDBCASS;
import java.sql.*;
public class Ass10 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d= new com.mysql.cj.jdbc.Driver();
		
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		PreparedStatement pstmt=conn.prepareStatement("select d.department_id,d.department_name,e.employee_id,e.employee_name from departments d left join employees e on d.department_id=e.department_id ORDER BY d.department_name");
		
		ResultSet rs=pstmt.executeQuery();
		
		while(rs.next()) {
			System.out.println(rs.getInt("department_id")+"\t"+rs.getString("department_name")+"\t\t"+rs.getInt("employee_id")+"\t"+rs.getString("employee_name"));
		}

	}

}
