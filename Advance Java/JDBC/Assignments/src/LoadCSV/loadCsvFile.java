//Steps
//Add java.sql & java.io  package in application 
//Create reference of BufferedReader class 
//Read csv file line by line 
//We can split every line by comma (so we array of string  )
//Match array of string data with column in table as per their index 
//Write JDBC code and store column data in table 


package LoadCSV;
import java.sql.*;
import java.io.*;
public class loadCsvFile {

	public static void main(String[] args) throws Exception{
		
		
		File f=new File("");
		String path=f.getAbsolutePath()+"\\src\\data\\emp.csv";
		//System.out.println(path);
		FileReader fr=new FileReader(path);
		
		BufferedReader br=new BufferedReader(fr);
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/demo","root","root");
		
		String data;
		int val=0;
		if(conn!=null) {
			System.out.println("Database is connected ");
			
			while((data=br.readLine())!=null) {
				String[] cols=data.split(",");
				
				PreparedStatement pstmt=conn.prepareStatement("insert into employee values(?,?,?)");
				
				pstmt.setInt(1,Integer.parseInt(cols[0]));
				pstmt.setString(2,cols[1]);
				pstmt.setInt(3,Integer.parseInt(cols[2]));
				
				val=pstmt.executeUpdate();
			}
			
			if(val>0) {
				System.out.println("Csv file loaded successfully");
			}else {
				System.out.println("Csv file is not get loaded");
			}
			
			
			
		}else {
			System.out.println("database is not connected ");
		}

	}

}
