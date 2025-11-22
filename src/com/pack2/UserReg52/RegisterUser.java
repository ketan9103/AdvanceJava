package com.pack2.UserReg52;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class RegisterUser {
	
	public static void register()
	{
		try 
		{
			
			System.out.println("========User Register========");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "ket");
			
			PreparedStatement ps = con.prepareStatement("insert into UserReg52 values (?,?,?,?,?,?,?)");
			
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter user name");
			String uname=sc.nextLine();
			System.out.println("Enter user Password");
			String pword=sc.nextLine();
			System.out.println("Enter user First name");
			String fname=sc.nextLine();
			System.out.println("Enter user Last Name");
			String lname=sc.nextLine();
			System.out.println("Enter user Address");
			String addr=sc.nextLine();
			System.out.println("Enter user Mail Id");
			String mid=sc.nextLine();
			System.out.println("Enter user Phone No.");
			String phno=sc.nextLine();
			ps.setString(1,uname);
			ps.setString(2,pword);
			ps.setString(3,fname);
			ps.setString(4,lname);
			ps.setString(5,addr);
			ps.setString(6,mid);
			ps.setString(7,phno);
			
			int k = ps.executeUpdate();
			if (k>0) {
				System.out.println("User Register Succesfull");
			}
			else
			{
				System.out.println("Failed");
			}
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}

}
