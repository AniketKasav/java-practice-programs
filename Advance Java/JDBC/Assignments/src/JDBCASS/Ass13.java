//Assignment 13: Find Customers Without Orders
//Tables: customers, orders
//Description: Identify customers who have never placed an order.
//Expected behavior:
//Use a LEFT JOIN between customers and orders.
//Filter for customers without matching orders.
//Display customer ID, name, email, and city.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass13 {

	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Database connected successfully");
			
			PreparedStatement pstmt=conn.prepareStatement("select c.customer_id,c.customer_name,c.email,c.city from "
					+ "customers c left join orders o on c.customer_id=o.customer_id where o.order_id is null");
			
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4));
			}
			
		}else {
			System.out.println("Database is not connected");
		}

	}

}
