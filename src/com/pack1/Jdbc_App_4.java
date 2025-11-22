package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Jdbc_App_4 
{
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:XE";
	String DBuname="system";
	String DBpwd="ketan";
	String sqlQuery1="select * from ";
	
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect()
	{
		Connection con=null;
		try
		{
		Class.forName(driver);
		con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
		System.out.println("Connected");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	 void meth1()
	 {
		 System.out.println("Getting table data");
		 Connection con = connect();
		 try
		 {
			 Statement stm = con.createStatement();
			 System.out.println("Enter the table name ");
			 ResultSet rs = stm.executeQuery(sqlQuery1.concat(sc.nextLine()));
			 while(rs.next())
			 {
				 System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
			 }
			 
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
		 }
	 }
	 
	 void meth2()
	 {
		 System.out.println("Inserting the Data ");
		 Connection con = connect();
		 try
		 {
			 Statement stm = con.createStatement();
			 
			 System.out.println("Enter the EMPLOYEE ID");
			 String empId = sc.nextLine();
			 
			 System.out.println("Enter the EMPLOYEE First Name");
			 String empFname = sc.nextLine();
			 
			 System.out.println("Enter the EMPLOYEE Last Name");
			 String empLname = sc.nextLine();
			 
			 System.out.println("Enter the EMPLOYEE Salary");
			 int empEsal = Integer.parseInt(sc.nextLine());
			 
			 System.out.println("Enter the EMPLOYEE Add");
			 String empEadd = sc.nextLine();
			 
			 int rowCount=stm.executeUpdate("insert into employee values ('"+empId+"','"+empFname+"','"+empLname+"',"+empEsal+",'"+empEadd+"')");
			// int rowCount=stm.executeUpdate("insert into employee values ('"+empId+"','"+empFname+"','"+empLname+"',"+empEsal+",'"+empEadd+"')");
			 if(rowCount==1)
			 {
				System.out.println("Data Inserted");
				
			 }
			 else
			 {
				 System.out.println("Data Not Inserted");
			 }
			 
			 
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
		 }
	 }
	 public static void main(String[] args)
	 {
		 Jdbc_App_4 obj = new Jdbc_App_4();
		 //obj.meth1();
		 obj.meth2();
	 }
}
