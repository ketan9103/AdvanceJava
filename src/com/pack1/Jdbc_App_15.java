//14-03-2025

package com.pack1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import javax.sql.RowSetMetaData;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;



public class Jdbc_App_15 
{
	String driver= "oracle.jdbc.OracleDriver";
	String DBurl ="jdbc:oracle:thin:@127.0.0.1:1521:xe";
	String DBuname = "system";
	String dBpwd= "ketan";
	
	String sqlQuery1="select efname from emp where eid=? ";
	Connection connect()
	{	
		Connection con=null;
		
		try 
		{
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl,DBuname,dBpwd);
			System.out.println("Connected");
			DatabaseMetaData dbmtdt=con.getMetaData();
			System.out.println(dbmtdt.getDatabaseProductName());
			System.out.println(dbmtdt.getDatabaseMajorVersion());
			System.out.println(dbmtdt.getDriverName());
			System.out.println(dbmtdt.supportsStoredProcedures());
			
			PreparedStatement pstmt =con.prepareStatement(sqlQuery1);
			ParameterMetaData pmtdt = pstmt.getParameterMetaData();
			System.out.println(pmtdt.getParameterCount());
			
	//Those are unsupported by oracle version		
			
//			System.out.println(pmtdt.getParameterType(1));
//			System.out.println(pmtdt.getParameterMode(1));
//			System.out.println(pmtdt.isNullable(1));
			
			
			pstmt.setString(1, "102");
			ResultSet rs = pstmt.executeQuery();
			System.out.println("--------ResulsetMetadata-----");
			ResultSetMetaData rsmtdt= rs.getMetaData();
			
			System.out.println(rsmtdt.getColumnCount());
			System.out.println(rsmtdt.getColumnName(1));
			System.out.println(rsmtdt.getColumnDisplaySize(1));
			System.out.println(rsmtdt.isAutoIncrement(1));
			
			
			RowSetFactory rsf=RowSetProvider.newFactory();
			CachedRowSet crs=rsf.createCachedRowSet();
			
			crs.setUrl(DBurl);
			crs.setUsername(DBuname);
			crs.setPassword(dBpwd);
			
			System.out.println("Connection created\n");
			crs.setCommand("select * from employee");
			crs.execute();
			
			RowSetMetaData rowmtdt=(RowSetMetaData)crs.getMetaData();
			System.out.println(rowmtdt.getColumnCount());
			System.out.println(rowmtdt.getColumnName(5));
			System.out.println(rowmtdt.getColumnType(5));
			
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}		
		return con;
	}
	
	public static void main(String[] args) 
	{
		new Jdbc_App_15().connect();
		
	}
}
