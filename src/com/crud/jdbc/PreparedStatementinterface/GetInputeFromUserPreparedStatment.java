package com.crud.jdbc.PreparedStatementinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class GetInputeFromUserPreparedStatment {
//	   - PreparedStatement(I) extends Statement(I).
//     - Using preparedStatement we can provide runtime values in Query.
//     - No need to perform extra Concatenation.
	public static void main(String arg[]) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
		
		Scanner sc=new Scanner(System.in);

		String insert="insert into stud values(?,?,?)";
		
		//positional parameter= ?
		
		System.out.println("enter rollno");
		int rn=sc.nextInt();
		
		System.out.println("enter name");
		String nm=sc.next();
		
		System.out.println("enter branch");
		String br=sc.next();
		
		PreparedStatement ps=con.prepareStatement(insert);
		
		ps.setInt(1, rn);
		ps.setString(2,nm);
		ps.setString(3,br);
		
		
		ps.execute();
		
		con.close();
		System.out.println("done.....!");
		
		
		

		
	}
}
