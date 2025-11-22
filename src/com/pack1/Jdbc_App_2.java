package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Jdbc_App_2 
{
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:XE";
	String DBuname="system";
	String DBpwd="ketan";
	String sqlQuery1="select * from Employee";
	String sqlQuery2="select * from Employee where EID='107' ";
	
	void meth1()
	{
		System.out.println("\n Connectiong to the database ");
		try
		{
			Class.forName(driver);
			System.out.println("Driver Loaded");
			Connection con = DriverManager.getConnection(DBurl,DBuname,DBpwd);
			System.out.println("\n Connection succesfull");
			Statement stm=con.createStatement();
			ResultSet rs=stm.executeQuery(sqlQuery1);
			while(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
				//break;
			}
			System.out.println("\n Data recived");
			
		}
		catch(Exception e)
		{
			System.out.println("Problem Occured");
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		Jdbc_App_2 obj = new Jdbc_App_2();
		obj.meth1();
	}
}
	
