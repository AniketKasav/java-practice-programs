//How to call procedure with out parameter 
//Steps.
//1.Open Database 
//2.Create procedure with Out parameter 
//Example: we want to fetch employee salary by using its id using procedure 
//mysql> delimiter //
//mysql> create procedure getEmployeeSalaryById(OUT empsal int(5),IN empid int(5))
//    -> begin
//    -> select salary INTO empsal from employee where eid=empid;
//    -> end
//    -> //
//Query OK, 0 rows affected, 2 warnings (0.01 sec)
//
//3.Create JDBC program 
//4.Call procedure : if we want to call procedure we have to create reference of CallableStatement interface 
//Syntax: CallableStatement ref=connref.prepareCall(“{call procedurename(?,?...?)}”);
//
//5.Pass in parameter and register out parameter 
//Note: if we want to register the out parameter we have method is registerOutParameter and 
//this method contain two parameter one is outer parameter index and one is outer parameter type 
//Generalize syntax : void registerOutParameter(int index, Types.typename) 

//6.Execute the procedure : if we want to execute the procedure we have execute() method of CallableStatement interface 



package CallableInterface;
import java.sql.*;
import java.util.*;
public class getValueFromProcedure {

	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/demo","root","root");
		
		if(conn!=null) {
			
			CallableStatement cstmt=conn.prepareCall("{call getSalary(?,?)}");
			
			cstmt.registerOutParameter(2,Types.INTEGER);
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the id : ");
			int id=sc.nextInt();
			
			cstmt.setInt(1, id);
			
			boolean result=cstmt.execute();
			
			if(!result) {
				
				int odata=cstmt.getInt(2);
				System.out.println("The salary is : "+odata);
				
			}else {
				System.out.println("Procedure is not get colled ..");
			}
			
			
		}else {
			System.out.println("Database is not connecteed ");
		}
	}

}
