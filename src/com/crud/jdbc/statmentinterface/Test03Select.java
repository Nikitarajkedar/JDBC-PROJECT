package com.crud.jdbc.statmentinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Test03Select {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
	String select="Select * from student1";
	Statement stmt=con.createStatement();
	
	ResultSet rs=stmt.executeQuery(select);  // ResultSet is just like Itarator for  itarating
	while(rs.next()) {
		System.out.println("******************");
		System.out.println("Student RollNo :"+rs.getInt(1));
		System.out.println("Student Name :"+rs.getString(2));
		System.out.println("Student Adress :"+rs.getString(3));
	}
	}

}
