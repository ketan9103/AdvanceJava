package com.pack2.Bank52;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class TransactionManagement {

	public static void main(String[] args) {
		try 
		{
			Scanner sc = new Scanner(System.in);
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "ket");
			
			PreparedStatement ps1 = con.prepareStatement("select * from bank52 where accno=?");
			PreparedStatement ps2 = con.prepareStatement("update bank52 set bal= bal+? where accno=?");
			
//			System.out.println(con.getAutoCommit());
			con.setAutoCommit(false);
//			System.out.println(con.getAutoCommit());
			
			Savepoint sp = con.setSavepoint();
			
			System.out.println("Enter Home AccNo.");
			long hAccNo = sc.nextLong();
			ps1.setLong(1, hAccNo);
			ResultSet rs = ps1.executeQuery();
			if(rs.next()) {
				float bl = rs.getFloat(3);
				System.out.println("Enter the benificiary acc no.");
				long bAccNo = sc.nextLong();
				ps1.setLong(1, bAccNo);
				ResultSet rs2 = ps1.executeQuery();
				
				if(rs2.next()) {
					System.out.println("Enter ammount to be transfered");
					float amt = sc.nextFloat();
					if(amt<=bl) {
					ps2.setFloat(1, -amt);
					ps2.setLong(2, hAccNo);
					int i = ps2.executeUpdate();
					
					ps2.setFloat(1, amt);
					ps2.setLong(2, bAccNo);
					int j = ps2.executeUpdate();
					if(i==1 && j==1) {
						System.out.println("Transation Succesfull");
						con.commit();
					}else{
						System.out.println("Transation Filed...");
						con.rollback(sp);
					}
					}else 
					{
						System.out.println("Insufficiant Balance");
					}
					
				}else {
					System.out.println("Invalid benificiary Acc No.");
				}
				
				
			}else {
				System.out.println("Invalid Holder Account Number");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		

	}

}
