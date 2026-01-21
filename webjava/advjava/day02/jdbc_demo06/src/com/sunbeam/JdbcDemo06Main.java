package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcDemo06Main {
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
		try(Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD)) {
			String sql = "SELECT * FROM books WHERE subject='C'";
			try(PreparedStatement stmt = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY)) {
				try(ResultSet rs = stmt.executeQuery()) {
					// forward traversal
					// initial position -- before first
					while(rs.next()) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						System.out.println("Fwd: " + id + ", " + name);
					}
					System.out.println();
					
					// backward traversal
					rs.afterLast(); // start from after last pos
					while(rs.previous()) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						System.out.println("Rev: " + id + ", " + name);
					}
					System.out.println();
					
					// jump to 3rd row
					if(rs.absolute(3)) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						System.out.println("3rd row: " + id + ", " + name);						
					}
					else
						System.out.println("3rd row not avail.");
					System.out.println();
					
					// jump 2 rows backward
					if(rs.relative(-2)) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						System.out.println("1st row: " + id + ", " + name);						
					}
					else
						System.out.println("cant jump 2 rows back.");
					System.out.println();
					
					// jump to last row
					if(rs.last()) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						System.out.println("last row: " + id + ", " + name);						
					}					
					System.out.println();

					// jump to first row
					if(rs.first()) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						System.out.println("first row: " + id + ", " + name);						
					}					
					System.out.println();
				}
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
