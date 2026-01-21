package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

// SQL Injection Demo
//	Case 1: User Input = 500
//		SELECT * FROM books WHERE price > 500;
//		Expected output
//	Case 2: User Input = 500 OR 1 = 1
//		SELECT * FROM books WHERE price > 500 OR 1 = 1;
//		Unexpected output -- All records fetched.

public class Demo02Main {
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
		// input min price from user
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter price: ");
		String price = sc.nextLine();
		// create connection
		String url = "jdbc:mysql://localhost:3306/classwork";
		String user = "dmc";
		String passwd = "dmc";
		try(Connection con = DriverManager.getConnection(url, user, passwd)) {
			// create statement
			try(Statement stmt = con.createStatement()) {
				// execute query and process result
				String sql = "SELECT * FROM books WHERE price > " + price;
				System.out.println("SQL: " + sql);
				try(ResultSet rs = stmt.executeQuery(sql)) {
					while(rs.next()) {
						int id = rs.getInt("id");
						String name = rs.getString("name");
						String author = rs.getString("author");
						String subject = rs.getString("subject");
						double pric = rs.getDouble("price");
						System.out.printf("%d, %s, %s, %s, %f\n", id, name, author, subject, pric);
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
