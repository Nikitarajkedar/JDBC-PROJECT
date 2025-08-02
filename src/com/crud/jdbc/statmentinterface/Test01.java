package com.crud.jdbc.statmentinterface;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test01 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//step 1 : Load Database Driver class
                 // Class.forName("com.mysql.cj.jdbc.Driver");//com.mysql.jdbc.Driver aplya jar file madhe asto to copy karun past karave
		//step 2 : Establish Database Connection ( URL ,username , password) 
                  Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
        //step 3 : Create a SQL Query 
                  String sql="create table student1(rollno int,name varchar(25),address varchar(30))";
                  String sql1="insert into student1 values(1,'ram','pune'),(1,'ram','pune')";
		//step 4 : Create Statement (I) object.
                  Statement stmt=con.createStatement();
		//step 5 : Execute the SQL Query 
                  stmt.execute(sql);
                  stmt.execute(sql1);

		//step 6 : Close the Database Connection

                  con.close();

          		System.out.println("Done...!");



	}

}
