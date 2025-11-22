package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Vector;

public class ConnectionPooling 
{
	private String dburl;
	private String dbUname;
	private String dbpwd;
	
	Vector<Connection> v = new Vector<Connection>();
	
	public ConnectionPooling (String dburl, String dbUname,String dbpwd)
	{
		this.dburl=dburl;
		this.dbUname=dbUname;
		this.dbpwd=dbpwd;
		
	}
	
	void con_Initiliazation()
	{
		System.out.println("Cresting '5' Connection Objects\n");
		while(v.size()<5)
		{
			try
			{
				Connection con=DriverManager.getConnection(dburl,dbUname,dbpwd);
				v.addElement(con);
			}
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		System.out.println("Below are the Connection objects available in thr Pool\n");
		for(Object o:v) {
			System.out.println(o);
		}
	}
	Connection con_Acquisition()
	{
		Connection con=v.get(0);
		v.remove(0);
		return con;
	}
	void con_return(Connection con)
	{
		System.out.println("\nAfter Returning Connection object back into the POOL");
		v.addElement(con); 
		System.out.println("Below are the Connection objects available in thr Pool\n");
		for(Object o:v) {
			System.out.println(o);
		}
	}
}
