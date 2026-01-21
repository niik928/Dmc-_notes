package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcDemo07Main {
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
		try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD)) {
			String sql = "SELECT * FROM books";
			try (PreparedStatement stmt = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE,
					ResultSet.CONCUR_UPDATABLE)) {
				try (ResultSet rs = stmt.executeQuery()) {
					/*
					// insert row using rs
					if(rs.last()) {
						rs.moveToInsertRow(); // new temp row in rs memory
						rs.updateInt(1, 51); // changes done in rs
						rs.updateString(2, "Yugandhar"); // changes done in rs
						rs.updateString(3, "Shivaji"); // changes done in rs
						rs.updateString(4, "novel"); // changes done in rs
						rs.updateDouble(5, 300.0); // changes done in rs
						rs.insertRow(); // insert row in db
						System.out.println("New Row Inserted in Db");
					}
					*/
					/*
					// update row using rs -- 14th row
					if(rs.absolute(14)) { // jump to row to be updated
						rs.updateString(4, "Novell"); // changes done in rs
						rs.updateDouble(5, 400.0); // changes done in rs
						rs.updateRow(); // send changes to db
						System.out.println("New Row Updated in Db");
					}
					*/
					/*
					// forward traversal
					// initial position -- before first
					rs.beforeFirst();
					while (rs.next()) {
						int id = rs.getInt(1);
						String name = rs.getString(2);
						String subject = rs.getString(4);
						double price = rs.getDouble(5);
						System.out.println("Fwd: " + id + ", " + name + ", " + subject + ", " + price);
					}
					System.out.println();
					*/
					// delete row using rs -- 14th row
					if(rs.absolute(14)) { // jump to row to be deleted
						rs.deleteRow(); // delete current row from rs as well as from db
						System.out.println("New Row Deleted From Db");
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
