package com.pack1;
import java.sql.Connection;
import java.sql.DriverManager;

public class Jdbc_App_1 
{
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:XE";
	String DBuname="system";
	String DBpwd="ketan";
	
	void meth1()
	{
		System.out.println("Connecting java program to databse");
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
			System.out.println("Connection Succcesfully");
			con.close();
		}
		catch(Exception e)
		{
			System.out.println("Problem Occured");
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		Jdbc_App_1 obj = new Jdbc_App_1();
		obj.meth1();
	}
}
