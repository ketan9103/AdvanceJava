package com.pack3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Vector;

public class ConnectionPooling {
	String DBurl;
	String DBuname;
	String DBpwd;

	public ConnectionPooling(String DBurl, String DBuname, String DBpwd) {
		this.DBurl = DBurl;
		this.DBuname = DBuname;
		this.DBpwd = DBpwd;
	}

	public Vector<Connection> v = new Vector<Connection>();

	public void createConnections() {
		try {
			while (v.size() < 5) {
				System.out.println("Pool is not Full...");
				Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
				v.add(con);
				System.out.println(con);
			}
			if (v.size() == 5) {
				System.out.println("Pool is Full...");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public synchronized Connection useConnection()throws Exception
	{
		Connection con = v.elementAt(0);
		
		v.removeElementAt(0);
		return con;		
	}
	
	public synchronized void returnConnection(Connection con)
	{
		v.addElement(con);
		
		System.out.println("Connection added back to pool...");
	}
}
