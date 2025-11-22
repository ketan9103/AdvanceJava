package com.pack1;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class Jdbc_App_7 {
	
	String driver = "oracle.jdbc.OracleDriver";
	String DBurl = "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = "ketan";
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect()
	{
		Connection con = null;
		
		try 
		{
			Class.forName(driver);
			con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
		
			System.out.println("Conected successfully");
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return con;
	}
	
	void patientOperation()
	{
		System.out.println("------------WELCOME TO PATINET DATABASE------------");
		
		
		try 
		{
			Connection con = connect();
			PreparedStatement insert1 = con.prepareStatement("insert into patient values (?,?,?,?)");
			PreparedStatement getData = con.prepareStatement("select * from patient ");
			PreparedStatement retriveData = con.prepareStatement("select * from patient where pid=? ");
			PreparedStatement deleteData = con.prepareStatement("delete from patient where pid=?");
			PreparedStatement updateData= con.prepareStatement("UPDATE patient SET pname=? WHERE pid=?");
			
			
			while(true)
			{
				System.out.println("1) Add Patient data \n2) View patient data \n3) Retrive patient data \n4) Update patient data \n5) Delete patient data\n6) Exit\n");
				System.out.println("Enter your choice");
				int choice = sc.nextInt();	// Leaves a newline character in buffer
				sc.nextLine();				// <-----Solution : Consume leftover newline
				
				switch (choice) {
				case 1:
					System.out.println("Adding patient data ");
					
					System.out.println("Enter the patient ID");
					String piddd= sc.nextLine();
					
					System.out.println("Enter the patient name");
					String pname= sc.nextLine();
					
					System.out.println("Enter the patient age");
					int age= sc.nextInt();		// Leaves a newline character in buffer
					sc.nextLine();				// <-----Solution : Consume leftover newline
					
					System.out.println("Enter the patinet Contact Numbre");
					long pcontact= sc.nextLong();		// Leaves a newline character in buffer
					sc.nextLine();						// <-----Solution : Consume leftover newline
					
					insert1.setString(1, piddd);
					insert1.setString(2, pname);
					insert1.setInt(3, age);
					insert1.setLong(4, pcontact);
					
					int rowCount=insert1.executeUpdate();
					
					if (rowCount==1) 
					{
						System.out.println("Data inserted...");
					} 
					else 
					{
						System.out.println("Data not inserted !!! ");
					}
					
					break;
					
				case 2:
					System.out.println("Viewing patient data");
					ResultSet rs = getData.executeQuery();
					while(rs.next())
					{
						System.out.println(rs.getString(1)+" "+ rs.getString(2)+" "+ rs.getInt(3)+" "+rs.getLong(4));
					}
					
					
					break;
					
				case 3:
					System.out.println("Retriving patient data");
					
					System.out.println("Enter patient ID");
					String pid = sc.nextLine();
					
					retriveData.setString(1, pid);
					ResultSet rs1 = retriveData.executeQuery();
					
					while(rs1.next())
					{
						System.out.println(rs1.getString(1)+" "+ rs1.getString(2)+" "+ rs1.getInt(3)+" "+rs1.getLong(4));
					}					
					
					break;
					
				case 4:
					System.out.println("Updating patient data");
					
					System.out.println("Enter the patient id");
					String pidd= sc.nextLine();
					
					System.out.println("Enter the patient name");
					String pname2=sc.nextLine();
					
					updateData.setString(2, pidd);
					updateData.setString(1, pname2);
					int rowCount1 = updateData.executeUpdate();
					
					if (rowCount1>0) {
						System.out.println("Data deleted");
					}
					else {
						System.out.println("Patient data is not there");
					}
					
					break;
					
				case 5:
					System.out.println("Deleting patient data");
					
					System.out.println("Enter patient id");
					String pid1=sc.nextLine();
					deleteData.setString(1, pid1);
					
					int rowCount2= deleteData.executeUpdate();
					
					if (rowCount2==1)
					{
						System.out.println("Data deleted");
					}
					else {
						System.out.println("failed");
					}
					
					
					break;
					
				case 6:
					System.out.println("Thank you for visiting");
					System.exit(0);
					break;
				default:
					System.out.println("Invalid choice");
					break;
				}
				
			}
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args)
	{
		Jdbc_App_7 obj = new Jdbc_App_7();
		obj.patientOperation();
	}
}
