package com.pack1;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class Jdbc_App_11 {
	String driver= "oracle.jdbc.OracleDriver";
	String DBurl= "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = " ketan";
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect()
	{
		Connection con=null;
		try
		{
		Class.forName(driver);
		con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
		System.out.println("<===== CONNECTED =====>\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	void registration()
	{
		Connection con= connect();
		
		try
		{
			
		CallableStatement cstmt=con.prepareCall("{call InsertEmpData1 (?,?,?,?,?,?,?)}");
		
		System.out.println("<===== EMPLOYEE REGISTRATION PANEL =====>\n");
		
		System.out.println("Enter empId");
		String e_id= sc.nextLine();
		
		System.out.println("Enter FIrst Name");
		String e_fname = sc.nextLine();
		
		System.out.println("Enter Last Name");
		String e_lname = sc.nextLine();
		
		System.out.println("Enter Phone Number");
		long e_phone = Long.parseLong(sc.nextLine());
		
		System.out.println("Enter Mail ID");
		String e_mail = sc.nextLine();
		
		System.out.println("Enter Address");
		String e_add = sc.nextLine();
		
		System.out.println("Enter Password");
		String e_pwd = sc.nextLine();
		
		
		cstmt.setString(1, e_id);
		cstmt.setString(2, e_fname);
		cstmt.setString(3, e_lname);
		cstmt.setLong(4, e_phone);
		cstmt.setString(5, e_mail);
		cstmt.setString(6, e_add);
		cstmt.setString(7, e_pwd);
		
		if(cstmt.execute())
		{
			System.out.println("Pls enter valid data \n");
		}
		else 
		{
			System.out.println("Registrantion Completed \n");
		}
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	boolean logIn()
	{
		
		Connection con = connect();
		System.out.println("<===== LOGIN PANEL =====>");
		
		try 
		{
			PreparedStatement pstm = con.prepareStatement("select eid,pwd from emp where eid=?");
			
			System.out.println("Enter EID");
			String e_id = sc.nextLine();
			
			System.out.println("\nEnter Password");
			String e_pwd = sc.nextLine();
			
			pstm.setString(1, e_id);
			ResultSet rs = pstm.executeQuery();
			
			if (rs.next())
			{
				String id = rs.getString(1);
				String pwd = rs.getString(2);
				
				if (id.equals(e_id) && pwd.equals(e_pwd)) 
				{					
					System.out.println("\nLogin Successfully ");
					return true;
				}
				else
				{
					System.out.println("\nEnter valid UserId and Password");
					return false;
				}
			}
			else 
			{
				System.out.println(" ");
				return false;
			}
			
		}
		catch (Exception e)
		{
			e.printStackTrace();
			return false;
		}
	}
	
	void viewProfile()
	{
		Connection con=connect();
		System.out.println("<===== USER PROFILE =====>");
		try 
		{
			CallableStatement cstm= con.prepareCall("{call RetriveEmpData2 (?,?,?,?,?,?)}");
			
			System.out.println("Enter empId");
			String e_id=sc.nextLine();
			
			cstm.setString(1, e_id);
			
			cstm.registerOutParameter(2, Types.VARCHAR);
			cstm.registerOutParameter(3, Types.VARCHAR);
			cstm.registerOutParameter(4, Types.INTEGER);
			cstm.registerOutParameter(5, Types.VARCHAR);
			cstm.registerOutParameter(6, Types.VARCHAR);
		
			cstm.execute();
			
			System.out.println("\nEId 		 : "+ e_id);
			System.out.println("First Name   : "+ cstm.getString(2));
			System.out.println("Last Name 	 : "+ cstm.getString(3));
			System.out.println("Phone Number : "+ cstm.getLong(4));
			System.out.println("Email 		 : "+ cstm.getString(5));
			System.out.println("Address		 : "+ cstm.getString(6));
			
			
		} 
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		
	}
	
	void updateEmpData()
	{
		Connection con=connect();
		System.out.println("<===== UPDATION PANEL =====>");
		
		try
		{
			
			while(true)
			{
				
				System.out.println("1 : For Update First Name ");
				System.out.println("2 : For Update Last Name ");
				System.out.println("3 : For Update Phone Number ");
				System.out.println("4 : For Update Email Id ");
				System.out.println("5 : For Update Address ");
				System.out.println("6 : For Update Exit ");
				
				System.out.println("Enter the Your Choice");
				int choice = sc.nextInt();
				sc.nextLine();
				
			switch (choice) {
			
			case 1:
				
				PreparedStatement updateData= con.prepareStatement("UPDATE emp SET efname=? WHERE eid=?");
				System.out.println("<===== UPDATE PANAL =====>");
				
				System.out.println("Enter the EId");
				String eid= sc.nextLine();
				
				System.out.println("Enter the First name");
				String efname2=sc.nextLine();
				
				updateData.setString(2, eid);
				updateData.setString(1, efname2);
				
				int rowCount1 = updateData.executeUpdate();
				
				if (rowCount1>0) {
					System.out.println("Data updated");
				}
				else {
					System.out.println("Employee  data is not there");
				
				}
				break;
				
			case 2:
				
				PreparedStatement updateData2= con.prepareStatement("UPDATE emp SET elname=? WHERE eid=?");
				System.out.println("Updating Last Name");
				
				System.out.println("Enter the EId");
				String eid2= sc.nextLine();
				
				System.out.println("Enter the Last name");
				String elname2=sc.nextLine();
				
				updateData2.setString(2, eid2);
				updateData2.setString(1, elname2);
				
				int rowCount2 = updateData2.executeUpdate();
				
				if (rowCount2>0) {
					System.out.println("Data updated");
				}
				else {
					System.out.println("Employee  data is not there");
				}
				
				break;
				
			case 3:
				PreparedStatement updateData3= con.prepareStatement("UPDATE emp SET ephone=? WHERE eid=?");
				System.out.println("Updating Phone Number");
				
				System.out.println("Enter the EId");
				String eid3= sc.nextLine();
				
				System.out.println("Enter the Phone Number");
				Long ephone=sc.nextLong();
				
				updateData3.setString(2, eid3);
				updateData3.setLong(1, ephone);
				
				int rowCount21 = updateData3.executeUpdate();
				
				if (rowCount21>0) {
					System.out.println("Data updated");
				}
				else {
					System.out.println("Employee  data is not there");
				}
				break;
				
			case 4:
				PreparedStatement updateData4= con.prepareStatement("UPDATE emp SET email=? WHERE eid=?");
				System.out.println("Updating Email ");
				
				System.out.println("Enter the EId");
				String eid4= sc.nextLine();
				
				System.out.println("Enter the Email");
				String mail=sc.nextLine();
				
				updateData4.setString(2, eid4);
				updateData4.setString(1, mail);
				
				int rowCount4 = updateData4.executeUpdate();
				
				if (rowCount4>0) {
					System.out.println("Data updated");
				}
				else {
					System.out.println("Employee  data is not there");
				}
				
				break;
				
			case 5:
				PreparedStatement updateData5= con.prepareStatement("UPDATE emp SET eaddress=? WHERE eid=?");
				System.out.println("Updating Address");
				
				System.out.println("Enter the EId");
				String eid5= sc.nextLine();
				
				System.out.println("Enter the First name");
				String add=sc.nextLine();
				
				updateData5.setString(2, eid5);
				updateData5.setString(1, add);
				
				int rowCount5 = updateData5.executeUpdate();
				
				if (rowCount5>0) {
					System.out.println("Data updated");
				}
				else {
					System.out.println("Employee  data is not there");
				}
				
				break;
				
			case 6:
				System.out.println("Thank You Visit again");
				System.exit(0);
				break;

			default:
				System.out.println("Enter the valid Choice");
				
				break;
			}
		}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	public static void main(String[] args) 
	{
		System.out.println("<===== WELCOME =====>");
		Jdbc_App_11 obj= new Jdbc_App_11();
		Scanner sc=new Scanner(System.in);
		System.out.println("1 : FOR REGISTRATION");
		System.out.println("2 : FOR LOGIN FOR PERFORMING OPERATION \n");
		int choice3=sc.nextInt();
		sc.nextLine();
		
		switch (choice3) {
		case 1:
			obj.registration();
			break;
		case 2:
			if (obj.logIn() == true) {
				while(true)
				{
					
					System.out.println("1 : FOR VIEW PROFILE ");
					System.out.println("2 : FOR UPDATE EMP DATA ");
					System.out.println("3 : FOR EXIT ");
					
					System.out.println("Enter the choice");
					int choice1 = sc.nextInt();
					sc.nextLine();
					
					switch (choice1) 
					{
											
						case 1:
							obj.viewProfile();
							break;
						case 2:
							obj.updateEmpData();
							break;
						case 3:
							System.out.println("THANK YOU SEE YOU AGAIN ... ");
							System.exit(0);
							break;
							
						default:
							System.out.println("ENTER VALID CHOICE ... ");
							break;
					}
				}	
			}
			
			else 
			{
				System.out.println("ENTER VALID UID AND PASSWORD ... ");
			}
			break;

		default:
			System.out.println("ENTER VALID CHOICE");
			break;
		}
				
	}
	
}