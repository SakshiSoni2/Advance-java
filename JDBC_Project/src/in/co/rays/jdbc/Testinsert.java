package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Testinsert {
	public static void main(String[] args) throws SQLException {
		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			Statement stmt = conn.createStatement();
			int i = stmt.executeUpdate("insert into stuser values (1,'shyam','shrama','shyam@gmail.com','shyam1234','20-02-02'),(2,'riya','soni','riya@gmail.com','riya234','2009-09-06'),(3,'rohit','khede','rohit@gmail.com','rohit2345','2002-09-06'),(4,'karam','shahu','karam@gmail','karam1234','2001-09-07')");
			System.out.println("record inserted " + i + "row affected");
			
		} catch (Exception e) {
			System.out.println("exception :" + e.getMessage());
		} finally {
		}
	}
}
