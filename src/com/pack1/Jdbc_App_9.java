package com.pack1;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class Jdbc_App_9 {
	String DBurl="jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname="system";
	String DBpwd="ketan";
	
	void meth1()
	{
		System.out.println("Implimenting JDBCRowSet\n");
		try 
		{
			RowSetFactory rsf= RowSetProvider.newFactory();
			JdbcRowSet jrs=rsf.createJdbcRowSet();
			
			jrs.setUrl(DBurl);
			jrs.setUsername(DBuname);
			jrs.setPassword(DBpwd);
			
			System.out.println("Connection created");
			
			jrs.setCommand("select * from employee");
			jrs.execute();
			
			//jrs.close(); //It generate SQLRecoverableException because JdbcRowSet works only when connected to DB
			jrs.last();
			System.out.println(jrs.getString(1)+" "+jrs.getString(2)+" "+jrs.getString(3)+" "+ jrs.getInt(4)+" "+jrs.getString(5)+"\n");
			
			jrs.beforeFirst();
			while(jrs.next())
			{
				System.out.println(jrs.getString(1)+" "+jrs.getString(2)+" "+jrs.getString(3)+" "+ jrs.getInt(4)+" "+jrs.getString(5));
			}
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	void meth2()
	{
		System.out.println("Implementing ChechedRowSet \n");
		try 
		{
			RowSetFactory rsf=RowSetProvider.newFactory();
			CachedRowSet crs=rsf.createCachedRowSet();
			
			crs.setUrl(DBurl);
			crs.setUsername(DBuname);
			crs.setPassword(DBpwd);
			
			System.out.println("Connection created\n");
			
//			crs.setCommand("select eid,efname,esal from employee");
			
			crs.setCommand("select * from employee");
			crs.close();
			crs.execute();
			
//			while(crs.next())
//			{
//				System.out.println(crs.getString(1));
//			}
			
			crs.acceptChanges();
			
			crs.first();
			System.out.println(crs.getString(1)+" ===> "+crs.getInt(4));
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Jdbc_App_9 obj=new Jdbc_App_9();
		//obj.meth1();
		obj.meth2();
	}
}
