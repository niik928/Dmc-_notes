package com.sunbeam;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class jdbcDemo05Main {
/*
DELIMITER //

CREATE PROCEDURE SP_GetBookInfo(IN bId INT, OUT bName VARCHAR(40), OUT bPrice DOUBLE)
BEGIN
	SELECT name, price INTO bName, bPrice FROM books WHERE id=bId;
END;
//

DELIMITER ;

CALL SP_GetBookInfo(11, @name, @price);

SELECT @name, @price;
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
		int id = 11; // input from user
		try(Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD)) {
			String sql = "CALL SP_GetBookInfo(?, ?, ?)";
			try(CallableStatement stmt = con.prepareCall(sql)) {
				stmt.setInt(1, id);
				stmt.registerOutParameter(2, Types.VARCHAR);
				stmt.registerOutParameter(3, Types.DOUBLE);
				stmt.execute(); // execute SP
				String name = stmt.getString(2);
				double price = stmt.getDouble(3);
				System.out.println("Name: " + name + ", Price: " + price);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}








