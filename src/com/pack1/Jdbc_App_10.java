package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class Jdbc_App_10 
{
	String driver= "oracle.jdbc.OracleDriver";
	String DBurl= "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = "ketan";
	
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
		Connection con= connect();
		
		try
		{
		CallableStatement cstmt=con.prepareCall("{call InsertEmpData (?,?,?,?,?)}");
		
		System.out.println("Enter empId");
		String e_id= sc.nextLine();
		
		System.out.println("Enter empName");
		String e_name = sc.nextLine();
		
		System.out.println("Enter empDesg");
		String e_desg = sc.nextLine();
		
		System.out.println("Enter empSal");
		int e_bsal = Integer.parseInt(sc.nextLine());
		
		float e_tsal = e_bsal+(0.35f * e_bsal)+(0.15f * e_bsal);
		
		cstmt.setString(1, e_id);
		cstmt.setString(2, e_name);
		cstmt.setString(3, e_desg);
		cstmt.setInt(4, e_bsal);
		cstmt.setFloat(5, e_tsal);
		
		if(cstmt.execute())
		{
			System.out.println("Data NOT inserted");
		}
		else 
		{
			System.out.println("Data inserted");
		}
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void meth2()
	{
		Connection con=connect();
		try 
		{
			PreparedStatement updateData= con.prepareStatement("UPDATE patient SET pname=? WHERE pid=?");
			CallableStatement cstm= con.prepareCall("{call RetriveEmpData1 (?,?,?,?,?)}");
			
			System.out.println("Enter empId");
			String e_id=sc.nextLine();
			
			cstm.setString(1, e_id);
			
			cstm.registerOutParameter(2, Types.VARCHAR);
			cstm.registerOutParameter(3, Types.VARCHAR);
			cstm.registerOutParameter(4, Types.INTEGER);
			cstm.registerOutParameter(5, Types.FLOAT);
			
			cstm.execute();
			
			System.out.println("Employee id : "+ e_id);
			System.out.println("Employee Name : "+ cstm.getString(2));
			System.out.println("Employee Desg : "+ cstm.getString(3));
			System.out.println("Employee Bsal : "+ cstm.getInt(4));
			System.out.println("Employee Tsal : "+ cstm.getFloat(5));
			
		} 
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) 
	{
		new Jdbc_App_10().meth2();
	}
}
