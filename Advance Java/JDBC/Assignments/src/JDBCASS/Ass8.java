//Assignment 8: Display Orders by Amount and Date
//Table: orders
//Description: Retrieve orders belonging to a selected status and sort them by total amount 
//from highest to lowest, followed by order date from newest to oldest.
//Expected behavior:
//Accept an order status as input.
//Display order ID, customer ID, order date, amount, and status.
//Apply multiple sorting criteria using ORDER BY.


package JDBCASS;
import java.sql.*;
import java.util.*;

public class Ass8 {

	public static void main(String[] args) throws SQLException{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("Databsase connected successfully ");
			
			PreparedStatement pstmt=conn.prepareStatement("select * from orders where order_status=? order by total_amount desc,order_date desc");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the order status : ");
			String o_status=sc.nextLine();
			
			pstmt.setString(1, o_status);
			
			ResultSet rs=pstmt.executeQuery();
			
		   while(rs.next()) {
			   System.out.println(rs.getInt("order_id")+"\t"+rs.getInt("customer_id")+"\t"+rs.getDate("order_date")+"\t"+rs.getInt("total_amount")+"\t"+rs.getString("order_status"));
		   }
			
		}else {
			System.out.println("Database is not connected ");
		}
		
		
		
	}

}
