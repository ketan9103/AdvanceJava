package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Savepoint;

public class Jdbc_App_12 {
	String driver= "oracle.jdbc.OracleDriver";
	String DBurl= "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = "ketan";
		
	void meth1()
	{
		
		System.out.println("Prapairing for transaction management");
		try 
		{
			Class.forName(driver);
			Connection con= DriverManager.getConnection(DBurl,DBuname,DBpwd);
			System.out.println("\n AutoCommit() :"+con.getAutoCommit());
			con.setAutoCommit(false);
			System.out.println("After disableing AutoCommit : "+con.getAutoCommit());
			con.commit();
			Savepoint sp2 = con.setSavepoint();
			con.rollback();
//			con.releaseSavepoint(sp2);
			
			
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) 
	{
		new Jdbc_App_12().meth1();
	}
}
