package com.crud.jdbc.PreparedStatementinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PerticularRollNOGetData {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
	
	PreparedStatement ps=con.prepareStatement("select* from stud where rollno=?");

	Scanner sc=new Scanner(System.in);
	System.out.println("enter roll no");
	int rn=sc.nextInt();
	
	ps.setInt(1, rn);
	
	ResultSet rs=ps.executeQuery();
	
	if(rs.next()) {
		System.out.println("Sudent roll no :" +rs.getInt(1));
		System.out.println("Sudent name    :" +rs.getString(2));
		System.out.println("Sudent Branch  :" +rs.getString(3));

	}
	con.close();
	sc.close();
}
}
