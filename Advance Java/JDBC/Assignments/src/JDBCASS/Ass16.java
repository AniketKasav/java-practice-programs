//Assignment 16: Calculate Total Project Hours
//Tables: employees, employee_projects, projects
//Description: Calculate the total number of hours worked by employees on each project.
//Expected behavior:
//Display project name and total hours worked.
//Use SUM() and GROUP BY.
//Use HAVING to display projects whose total hours exceed a user-provided value.
//Sort projects by total hours in descending order.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass16 {

	public static void main(String[] args) throws SQLException{
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("database is conneted successfully");
			
			PreparedStatement pstmt=conn.prepareStatement("select p.project_name,sum(ep.hours_worked) as total_hours from projects p "
					+ "inner join employee_projects ep on p.project_id=ep.project_id group by"
					+ " p.project_name having sum(ep.hours_worked)>?  order by total_hours desc");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the works hours : ");
			int work_hours=sc.nextInt();
			
			pstmt.setInt(1, work_hours);
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getString(1)+"\t"+rs.getInt(2));
			}
			
			
		}else {
			System.out.println("Database is not connected ..");
			
		}
		

	}

}
