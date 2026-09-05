package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Testsearch {
public static void main (String[]args) throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo","root","root");
		 Statement stmt = conn.createStatement();
		 ResultSet rs = stmt.executeQuery("select*from stuser");
		 while (rs.next()) {
			 System.out.println(rs.getInt("id"));
			 System.out.println(rs.getString("firstname"));
			 System.out.println(rs.getString("lastname"));
			 System.out.println(rs.getString("loginid"));
			 System.out.println(rs .getString("password"));
			 System.out.println(rs.getDate("dob"));
			 System.out.println("-------------");
		
		 }
			 
}
}
