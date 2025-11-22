package com.pack1;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import oracle.net.aso.b;

public class Jdbc_App_16 
{
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname="system";
	String DBpwd="ketan";
	
	String sqlQuery1="insert into mydata values (?,?)";
	String sqlQuery2="select PIC_DATA from mydata where id=?";
	
	void meth1()
	{
		System.out.println("Passing an Image into the DataBase");
		
		try 
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
			PreparedStatement pstmt= con.prepareStatement(sqlQuery1);
			pstmt.setString(1, "101");
			
				FileInputStream fis = new FileInputStream("C:\\tp\\couples.jpg");
				pstmt.setBlob(2, fis,fis.available());
				
				int rowCount=pstmt.executeUpdate();
				if(rowCount==0)
					throw new SQLException("Check the Query");
				System.out.println("Data Inserted");
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
	void meth2()
	{
		System.out.println("Retriving the Imaage from the database");
		try 
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
			PreparedStatement pstmt=con.prepareStatement(sqlQuery2);
			
			pstmt.setString(1, "101");
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
			{
				Blob b=rs.getBlob(1);
				byte arr[]=b.getBytes(1, (int)b.length());
				FileOutputStream fos=new FileOutputStream("C:\\tp\\couples1.jpg");
				fos.write(arr);
				System.out.println("Image REtrived Succesfully");
				fos.close();
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	
	public static void main(String[] args) 
	{
		Jdbc_App_16 obj= new Jdbc_App_16();
		
		//obj.meth1();
		obj.meth2();
		
	}
}
