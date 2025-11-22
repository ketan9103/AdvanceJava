package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Iterator;
import java.util.TreeSet;



public class Jdbc_App_3 {
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:XE";
	String DBuname="system";
	String DBpwd="ketan";
	String sqlQuery1="select * from Employee";
	
	void meth1()
	{
		System.out.println("Printing Eid from Employee table in a descending order");      
		
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, DBuname, DBpwd);
			Statement stm = con.createStatement();
			ResultSet rs=stm.executeQuery(sqlQuery1);
			TreeSet<Object> ts=new TreeSet<Object>() ;
			while(rs.next())
			{
				ts.add(rs.getString(1));
			}
			
			Iterator<Object> i=ts.descendingIterator();
			while(i.hasNext())
			{
				System.out.println(i.next());
			}
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) 
	{
		Jdbc_App_3 obj = new Jdbc_App_3();
		obj.meth1();
	}
}
