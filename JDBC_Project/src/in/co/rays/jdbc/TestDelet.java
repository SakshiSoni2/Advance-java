package in.co.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDelet {
	public static void main(String[] args) throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
		Statement stmt = conn.createStatement();
		int i = stmt.executeUpdate("delete from stuser where id = 4");

		System.out.println("record deleted " + i + " row affected");

	}
}
