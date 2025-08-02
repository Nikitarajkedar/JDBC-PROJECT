package com.crud.jdbc.statmentinterface;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class GetUserInpute {
public static void main(String arg[]) throws ClassNotFoundException, SQLException {
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/fd34","root","6200");

System.out.println("enter rollno");
Scanner sc=new Scanner(System.in);
int rn=sc.nextInt();
System.out.println("enter name");
String nm=sc.next();
System.out.println("enter branch");
String br=sc.next();
         //concatenate
		// number : "+variable_name+"
		// String : '"+variable_name+"'


String insert="insert into stud values("+rn+",'"+nm+"','"+br+"')";
Statement st=con.createStatement();
st.execute(insert);
con.close();
sc.close();
System.out.println("done.......!");
}
}
