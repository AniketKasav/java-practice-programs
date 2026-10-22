//Assignment 11: Display Employees Assigned to Projects
//Tables: employees, employee_projects, projects
//Description: Retrieve the names of employees, the projects they are working on,
//and the number of hours they have worked on each project.
//Expected behavior:
//Join all three tables using their related IDs.
//Display employee name, project name, hours worked, and assigned date.
//Filter records based on a project ID entered by the user.



package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass11 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			
			PreparedStatement pstmt=conn.prepareStatement("select e.employee_name,p.project_name,ep.hours_worked,ep.assigned_date from "
					+ "employees e inner join employee_projects ep on e.employee_id=ep.employee_id "
					+ "inner join projects p on ep.project_id=p.project_id where e.employee_id=?");
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the employee id : ");
			int emp_id=sc.nextInt();
			
			pstmt.setInt(1, emp_id);
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getString("employee_name")+"\t"+rs.getString("project_name")+"\t"+rs.getInt("hours_worked")+"\t"+rs.getDate("assigned_date"));
			}
			
			
		}else {
			System.out.println("Database is not connected ..");
		}
		
		
	}

}
