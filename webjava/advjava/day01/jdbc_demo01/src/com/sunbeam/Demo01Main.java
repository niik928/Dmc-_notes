package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo01Main {
	/*
	public static void main(String[] args) throws Exception {
		// load and register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		// create connection
		String url = "jdbc:mysql://localhost:3306/classwork";
		String user = "dmc";
		String passwd = "dmc";
		Connection con = DriverManager.getConnection(url, user, passwd);
		// create statement
		Statement stmt = con.createStatement();
		// execute query and process result
		String sql = "SELECT * FROM books";
		ResultSet rs = stmt.executeQuery(sql);
		while(rs.next()) {
			int id = rs.getInt("id");
			String name = rs.getString("name");
			String author = rs.getString("author");
			String subject = rs.getString("subject");
			double price = rs.getDouble("price");
			System.out.printf("%d, %s, %s, %s, %f\n", id, name, author, subject, price);
		}
		rs.close();
		// close connection and statement
		stmt.close();
		con.close();
	}
	*/

	// better programming practice :: exception handling and resource management
	static {
		try {
			// load and register driver -- one time
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1); // terminate application
		}		
	}
	
	public static void main(String[] args) {
		// create connection
		String url = "jdbc:mysql://localhost:3306/classwork";
		String user = "dmc";
		String passwd = "dmc";
		try(Connection con = DriverManager.getConnection(url, user, passwd)) {
			// create statement
			try(Statement stmt = con.createStatement()) {
				// execute query and process result
				String sql = "SELECT * FROM books";
				try(ResultSet rs = stmt.executeQuery(sql)) {
					while(rs.next()) {
						int id = rs.getInt("id");
						String name = rs.getString("name");
						String author = rs.getString("author");
						String subject = rs.getString("subject");
						double price = rs.getDouble("price");
						System.out.printf("%d, %s, %s, %s, %f\n", id, name, author, subject, price);
					}
				} // rs.close();
				// close connection and statement
			} //stmt.close();
		} // con.close();
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
