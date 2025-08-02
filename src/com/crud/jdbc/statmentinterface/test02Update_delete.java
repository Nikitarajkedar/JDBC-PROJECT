package com.crud.jdbc.statmentinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class test02Update_delete {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
  
//step 1 : Load Database Driver class
	Class.forName("com.mysql.cj.jdbc.Driver");
                                                                                                                           
//step 2 : Establish Database Connection ( URL ,username , password) 
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");
	
//step 3 : Create a SQL Query 
String insert ="insert into student1 values(1,'ram','pune'),(2,'sham','pune')";
     	
String update = "update student1 set name='Sham Kumar'  , address='pune'   where rollno =1";

  		//String delete = "delete from student1 where rollno =1";

//step 4 : Create Statement (I (interface)) object.
     Statement stmt = con.createStatement();
     
//step 5 : Execute the SQL Query 
     stmt.executeUpdate(insert);
     stmt.executeUpdate(update);
    // stmt.executeUpdate(delete);

//step 6 : Close the Database Connection

     con.close();

System.out.println("Done...!");



}
}
