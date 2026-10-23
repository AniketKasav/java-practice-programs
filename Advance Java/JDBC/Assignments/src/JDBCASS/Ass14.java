//Assignment 14: Count Employees in Each Department
//Tables: employees, departments
//Description: Calculate the number of employees working in each department.
//Expected behavior:
//Display department name and employee count.
//Use GROUP BY to group employees by department.
//Include departments with zero employees.
//Sort departments by employee count in descending order.


package JDBCASS;
import java.sql.*;

public class Ass14 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database is connected ");
			
			PreparedStatement pstmt=conn.prepareStatement(" select d.department_name,count(e.employee_id) as emp_count "
					+ "from departments d left join employees e on e.department_id=d.department_id group by d.department_name");
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getString(1)+"\t\t"+rs.getInt(2));
			}
			
		}else {
			System.out.println("Database is not connected ");
		}
	}

}
