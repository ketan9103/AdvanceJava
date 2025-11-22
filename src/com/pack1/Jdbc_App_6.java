package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;
import java.util.concurrent.locks.Condition;

public class Jdbc_App_6 {
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:XE";
	String DBuname="system";
	String DBpwd="ketan";
	
	String sqlQuery1="select * from lib ";
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
			System.out.println("Database is Connected");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	void printData()
	{
		Connection con=connect();
		System.out.println("Getting the table data \n");
		
		try
		{
			Statement stm= con.createStatement();
			ResultSet rs = stm.executeQuery(sqlQuery1);
			
			while(rs.next())
			{
				System.out.println(rs.getString(1)+" "+ rs.getString(2)+" "+ rs.getString(3)+" "+rs.getString(4)+" "+ rs.getInt(5) );
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void insertData()
	{
		Connection con=connect();
		try
		{
			Statement stm=con.createStatement();
			
			System.out.println("Enter the BookID");
			String bookId=sc.nextLine();
			
			System.out.println("Enter the BookName");
			String Bookname=sc.nextLine();
			
			System.out.println("Enter the Author");
			String author=sc.nextLine();
			
			System.out.println("Enter the Genere");
			String gener=sc.nextLine();
			
			System.out.println("Enter the Book Price");
			int price= Integer.parseInt(sc.nextLine());
			
			int rowCount =stm.executeUpdate("insert into lib values('"+bookId+"','"+Bookname+"','"+author+"','"+gener+"',"+price+")") ;
			
			if(rowCount==1)
			{
				System.out.println("Data inserted \n");
				
				System.out.println("Do you want to see table (yes/no) \n");
				String choice = sc.nextLine().toLowerCase();
				if("yes".equals(choice))
				{
					printData();
				}
				else
				{
					System.out.println("Thank you see you again \n");
				}
			}
			else
			{
				System.out.println("Data is not inserted \n");
			}
		}
		
		
		catch(SQLIntegrityConstraintViolationException e)
	    {
	        System.out.println("Duplicate empId's are NOT alloweds");
	    }
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void getData()
	{
		Connection con=connect();
		System.out.println("To retrive data.....");
		try
		{
			Statement stm=con.createStatement();
			System.out.println("Enter the BookId");
			String bookId=sc.nextLine();
			ResultSet rs = stm.executeQuery("select * from lib where bookId='"+bookId+"' ");
			if(rs.next())
			{
				System.out.println(rs.getString(1)+" "+ rs.getString(2)+" "+ rs.getString(3)+" "+rs.getString(4)+" "+ rs.getInt(5) );
			}
			else
			{
				System.out.println("/n There is no data with BookID "+bookId);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	void deleteData()
	{
		Connection con=connect();
		System.out.println("\n For deleteing data");
		
		try
		{
			Statement stm = con.createStatement();
			System.out.println("\n Enter the bookId to delete data");
			String bookId= sc.nextLine();
			int rowCount = stm.executeUpdate("delete from lib where bookId = '"+bookId+"' ");
			if(rowCount==1)
			{
				System.out.println("Data deleted successfully \n");
			}
			else
			{
				System.out.println(" Data doesn't exist in database");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public static void main(String[] args)
	{
		Jdbc_App_6 obj= new Jdbc_App_6();
		
//		System.out.println("1 ---> For view table");
//		System.out.println("2 ---> For insert data in a table");
//		System.out.println("1 ---> For retriving perticular data from table");
//		System.out.println("3 ---> For for deleting data from table");
//		
//		Scanner sc = new Scanner(System.in);
//		int Condition=sc.nextInt();
//		
//		
//		switch (Condition) {
//		case 1:
//			System.out.println("");
//			
//			break;
//
//		default:
//			break;
//		}
		//obj.printData();
		//obj.insertData();
		//obj.getData();
		obj.deleteData();
	
	}
	
}
