//Assignment 5: Update Order Status
//Table: orders
//Description: Update an order's status based on its order ID.
//The user should be able to change the status to Pending, Completed, or Cancelled.
//Expected behavior:
//Accept order ID and the new status.
//Update only the matching order.
//Display the number of affected rows.
//Validate the status before executing the update.


package JDBCASS;
import java.sql.*;
import java.util.*;
public class Ass5 {

	public static void main(String[] args) throws SQLException{
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/company","root","root");
		
		if(conn!=null) {
			System.out.println("database connected successfully ...");
			
			PreparedStatement pstmt=conn.prepareStatement("update orders set order_status=? where order_id=?");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the order_id");
			int o_id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the updated status : ");
			String status=sc.nextLine();
			
			pstmt.setString(1,status);
			pstmt.setInt(2,o_id);
			
			int val=pstmt.executeUpdate();
			if(val>0) {
				System.out.println("Status Updated successfully");
			}else {
				System.out.println("Status is not updated ");
			}
			
		}else {
			System.out.println("Database is not connected ");
		}

	}

}
