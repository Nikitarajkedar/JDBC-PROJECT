package com.crud.jdbc.PreparedStatementinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class GetInputUserStatmentInterface {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//-providing  runtime value  in JDBC : statment interface
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
		String create="create table stud(rollno int,name varchar(30),branch varchar(30))";
		Scanner sc=new Scanner(System.in);
		System.out.println("enter roll no.");
		int rn=sc.nextInt();
		System.out.println("enter name");
		String nm=sc.next();
		System.out.println("enter branch");
		String br=sc.next();
		
	        	// concatenate
				// number : "+variable_name+"
				// String : '"+variable_name+"'


		String insert="insert into stud values( "+ rn +" , '"+ nm +"' , '"+ br +"' )";
		
		Statement st= con.createStatement();
		st.execute(create);
		st.execute(insert);
		con.close();
		sc.close();
		System.out.println();
		
	}

}
