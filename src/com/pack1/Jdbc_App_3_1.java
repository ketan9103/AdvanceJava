package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Iterator;
import java.util.TreeSet;



public class Jdbc_App_3_1 {
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:XE";
	String DBuname="system";
	String DBpwd="ketan";
	String sqlQuery1="select * from Employee";
	String sqlQuery2="insert into employee values('201', 'Arundhati','pragati',7500,'VJD')" ;   
	
	void meth1()
	{
		System.out.println("Printing Eid from Employee table in a descending order");      
		
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, DBuname, DBpwd);
			Statement stm = con.createStatement();
			int rowCount=stm.executeUpdate(sqlQuery1);
			
			if(rowCount==0)
			{
				System.out.println("Data Modified");
			}
			else
			{
				System.out.println();
			}
			
//			//Iterator<Object> i=ts.descendingIterator();
//			while(i.hasNext())
//			{
//				System.out.println(i.next());
//			}
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) 
	{
		
	}
}