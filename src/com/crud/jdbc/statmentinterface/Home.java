package com.crud.jdbc.statmentinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Home {

	public static void main(String[] args) throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
			Statement stmt=con.createStatement();
			stmt.execute("create table Home(id int not null,name varchar(30) unique)");
			stmt.execute("insert into home values(10,'un-sauli'),(20,'mauli'),(101,'krushnkunj')");
			con.close();
		
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("done...!");
		

	}

}
