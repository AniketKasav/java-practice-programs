//Assignment 17: Calculate Customer Order Statistics
//Tables: customers, orders
//Description: Generate a report containing the number of orders and total order value for each customer.
//Expected behavior:
//Display customer name, total number of orders, and total order amount.
//Use COUNT() and SUM().
//Group records by customer.
//Use HAVING to show customers whose total order amount exceeds a specified value.
//Sort the results by total order amount in descending order.


package JDBCASS;
import java.sql.*;
import java.util.Scanner;
public class Ass17 {
	public static void main(String[] args) throws SQLException{
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database is connected ");
			
			PreparedStatement pstmt=conn.prepareStatement("select c.customer_name,count(o.order_id) as total_order,"
					+ "sum(o.total_amount) as total_order_amount from customers c inner join "
					+ "orders o on c.customer_id=o.customer_id group by c.customer_id "
					+ "having total_order_amount>? order by total_order_amount desc");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the amount : ");
			int amount=sc.nextInt();
			
			pstmt.setInt(1, amount);
			
			ResultSet rs=pstmt.executeQuery();
			System.out.println("Customer_name\t total_order\t total_order_amount");
			while(rs.next()) {
				System.out.println(rs.getString(1)+"\t\t\t"+rs.getInt(2)+"\t\t"+rs.getInt(3));
			}
			
			
		}else {
			System.out.println("Database is not connected ");
		}
		
		
		
	}
}
