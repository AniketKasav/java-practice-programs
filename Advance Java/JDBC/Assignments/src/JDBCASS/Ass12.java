//Assignment 12: Display Customers and Their Orders
//Tables: customers, orders
//Description: Retrieve customer information along with their order details.
//Expected behavior:
//Display customer name, email, order ID, order date, total amount, and status.
//Use an INNER JOIN.
//Accept a customer ID as input to filter the results.
//Sort orders by date in descending order.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass12 {

	public static void main(String[] args) throws SQLException {
		
		com.mysql.cj.jdbc.Driver d= new com.mysql.cj.jdbc.Driver();
		
		DriverManager.registerDriver(d);
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			
			PreparedStatement pstmt=conn.prepareStatement(" select c.customer_name,c.email,o.order_id,o.total_amount,o.order_date,o.order_status"
					+ " from customers c inner join orders o on c.customer_id=o.customer_id "
					+ "where c.customer_id=? order by order_date desc");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the employee id");
			int emp_id=sc.nextInt();
			
			pstmt.setInt(1, emp_id);
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getString("customer_name")+"\t"+rs.getString("email")+"\t"+rs.getInt("order_id")
				+"\t"+rs.getDate("order_date")+"\t"+rs.getInt("total_amount")+"\t"+rs.getString("order_status"));
			}
			
		}else {
			System.out.println("Database is not connected ");
		}

	}

}
