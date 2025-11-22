package com.pack1;

import java.sql.Connection;

public class Jdbc_App_14 
{
	String driver= "oracle.jdbc.OracleDriver";
	String DBurl= "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = "ketan";
	
	ConnectionPooling cp=new ConnectionPooling(DBurl, DBuname, DBpwd);
	void implementing_ConnectionPooling()
	{
		System.out.println("------ Initializatin------");
		cp.con_Initiliazation();

		System.out.println("\n********User-1*********");
		Connection con1=cp.con_Acquisition();
		System.out.println("After assigning Connection Object to User 1:"+cp.v.size());
		
		System.out.println("\n********User-2*********");
		Connection con2=cp.con_Acquisition();
		System.out.println("After assigning Connection Object to User 2:"+cp.v.size());

		System.out.println("\n********User-3*********");
		Connection con3=cp.con_Acquisition();
		System.out.println("After assigning Connection Object to User 3:"+cp.v.size());

		 cp.con_return(con1);
		 cp.con_return(con2);
		 cp.con_return(con3);
	}
	public static void main(String[] args) 
	{
		new Jdbc_App_14().implementing_ConnectionPooling();
	}
}
