package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Jdbc_App_8 {
	String driver = "oracle.jdbc.OracleDriver";
	String dBurl= "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = "ketan";
	
	Connection connect()
	{
		Connection con = null;
		
		try 
		{
			Class.forName(driver);
			con=DriverManager.getConnection(dBurl,DBuname,DBpwd);
			System.out.println("Connection created");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return con;
	}
	
	void meth1()
	{
		System.out.println("Emplement Scrollable ResultSet ====> READ_ONLY \n");
		
		Connection con = connect();
		try 
		{
//			Statement stm= con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			Statement stm = con.createStatement(1004,1007);
			ResultSet rs= stm.executeQuery("select * from employee");
			
			rs.afterLast();
			while (rs.previous()) 
			{
				System.out.println(rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) );
			}
			
			rs.last();
			System.out.println("\n"+rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) );
			
			rs.first();
			System.out.println("\n"+rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) +"\n");
			
			rs.beforeFirst();
			while (rs.next()) 
			{
				System.out.println(rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) );
			}
			
			rs.absolute(3);
			System.out.println("\n"+rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) +"\n");
			
			rs.absolute(-3);
			System.out.println("\n"+rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) +"\n");
			
			rs.relative(-3);
			System.out.println("\n"+rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) +"\n");
			
			rs.relative(1);
			System.out.println("\n"+rs.getString(1) +" "+ rs.getString(2) +" "+ rs.getString(3) +" "+ rs.getInt(4) +" "+rs.getString(5) +"\n");
				
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
		
		void meth2()
		{
			System.out.println("Implementing Scrollable ResultSet ====>  Updatable \n");
			Connection con = connect();
			
			try 
			{
				Statement stm = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
				ResultSet rs = stm.executeQuery("select eid,efname,esal from employee");
				
				while (rs.next())
				{
					String id = rs.getString(1);
					if (id.equals("104")) 
					{
						rs.updateInt("esal", 90000);
						rs.updateRow();
					}
				}
				
				Statement stm1 = con.createStatement();
				ResultSet rs1= stm1.executeQuery("select * from employee");
				
				while (rs1.next()) 
				{
						System.out.println(rs1.getString(1) +" "+ rs1.getString(2) +" "+ rs1.getString(3) +" "+ rs1.getInt(4) +" "+rs1.getString(5) );
				}
				
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
		}
	
	public static void main(String[] args) 
	{
		Jdbc_App_8 obj=new Jdbc_App_8();
//		obj.meth1();
		obj.meth2();
	}
}
