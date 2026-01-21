package com.sunbeam;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class JdbcDemo04Main {
/*
DELIMITER //

CREATE PROCEDURE SP_BooksInPriceRange(minPrice DOUBLE, maxPrice DOUBLE)
BEGIN
	SELECT * FROM books WHERE price BETWEEN minPrice AND maxPrice;
END;
//

DELIMITER ;

CALL SP_BooksInPriceRange(300, 500);
*/
	
	public static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String DB_URL = "jdbc:mysql://localhost:3306/classwork";
	public static final String DB_USER = "dmc";
	public static final String DB_PASSWD = "dmc";

	static {
		try {
			Class.forName(DB_DRIVER);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.exit(1);
		}		
	}
	
	public static void main(String[] args) {
		double min = 300; // input from user
		double max = 500; // input from user
		try(Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD)) {
			String sql = "CALL SP_BooksInPriceRange(?, ?)";
			try(CallableStatement stmt = con.prepareCall(sql)) {
				stmt.setDouble(1, min);
				stmt.setDouble(2, max);
				boolean isResultSet = stmt.execute();
				if(isResultSet) {
					try(ResultSet rs = stmt.getResultSet()) {
						while(rs.next()) {
							int id = rs.getInt("id");
							String name = rs.getString("name");
							String author = rs.getString("author");
							String subject = rs.getString("subject");
							double price = rs.getDouble("price");
							Book b = new Book(id, name, author, subject, price);
							System.out.println(b);
						}
					} // rs.close();
				} else {
					int count = stmt.getUpdateCount();
					System.out.println("Rows Affected: " + count);
				}
			} // stmt.close();
		} // con.close();
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

















