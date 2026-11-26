//How to call procedure using JDBC
//Open mysql 
//Create procedure 
//Create JDBC program 
//Create reference of CallableStatement interface 
//Call its execute() method 

package CallableInterface;
import java.sql.*;
import java.util.*;
public class CallProcedure {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/demo","root","root");

		if(conn!=null) {
			System.out.println("Database is connected ..");
			
			CallableStatement cstmt=conn.prepareCall("{call saveemp(?,?)}");
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter the employee name : ");
			String name=sc.nextLine();
			System.out.println("Enter the salary :");
			int sal=sc.nextInt();
			
			cstmt.setString(1, name);
			cstmt.setInt(2, sal);
			
			boolean result=cstmt.execute();
			if(!result) {
				System.out.println("Procedure executed successfully ");
			}else {
				System.out.println("Procedure is not executed ..");
			}
			
		}else {
			System.out.println("Database is not connected ..");
		}
	}

}
