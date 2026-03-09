package jdbcDemoAp;
import java.sql.*;
public class StudentManager {

		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/s22fullstack";
		 String un = "root";
		 String pwd = "TejaSwi@1234";
		 
		 public String insertData(Student S) throws Exception
		 {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con = DriverManager.getConnection(url, un, pwd);
		  String qry = "insert into student values(?,?,?)";
		  PreparedStatement ps = con.prepareStatement(qry);
		  
		  ps.setInt(1, S.getId());
		  ps.setString(2, S.getName());
		  ps.setString(3, S.getDept());
		  
		  ps.execute();
		     
		  con.close();
		  
		  return "Data has been inserted successfully";
		 
		
	}

}
