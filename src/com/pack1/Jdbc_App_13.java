package com.pack1;


import java.io.ObjectInputFilter.Status;
import java.security.interfaces.RSAKey;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;

public class Jdbc_App_13 {
	String driver= "oracle.jdbc.OracleDriver";
	String DBurl= "jdbc:oracle:thin:@localhost:1521:xe";
	String DBuname = "system";
	String DBpwd = "ketan";
	
	String sqlQuery1="update TRIANSEATAVAILABILITY set available_seat=available_seat-1 where trian_id=? and journey_date=? and class=? and available_seat>0";
	String sqlQuery2="insert into bookingdetails value (?,?,?,?,?)";
	String sqlQuery3="select payment_status from customerpayment where customer_id=?";
	
	void ticketBooking()
	{
		System.out.println("Implimenting transaction management");
		try 
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl,DBuname,DBpwd);
			
			System.out.println("Connection Created");
			con.setAutoCommit(false);
			
			if (con.getAutoCommit()) 
				System.out.println("AutoCommit created");
			else 
				System.out.println("AutoCommit Disabled ");
			
			PreparedStatement pstm=con.prepareStatement(sqlQuery1);
			
			pstm.setString(1, "12345");
			pstm.setString(2, "2024-10-10");
			pstm.setString(3, "sleeper");
			
			int rowCount=pstm.executeUpdate();
			if (rowCount==0)
				throw new SQLException("There are No seats available !!!");			
			else 
			{
				System.out.println("Seat is locked");
				Savepoint sp=con.setSavepoint();
				//con.commit;
				
				PreparedStatement pstm2=con.prepareStatement(sqlQuery2);
				pstm2.setString(1, "P1001");
				pstm2.setString(2, "12345");
				pstm2.setString(3, "C123");
				pstm2.setInt(4, 1);
				pstm2.setString(5, "Pending Payment");
				int rowCount2=pstm2.executeUpdate();
				if (rowCount2==0)
					throw new SQLException("Booking NOT done");
				con.commit();
				System.out.println("Booking record created successfully");
				System.out.println("Waiting for payment confirmation");
				
				PreparedStatement pstmt3=con.prepareStatement(sqlQuery3);
				pstmt3.setString(1, "C123");
				ResultSet rs=pstmt3.executeQuery();
				String status="fail";
				if(rs.next())
				{
					status=rs.getString(1);
					if (status.equals("Success"))
					{
						
					}
				}
				
				
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
//		new Jdbc_App_13().ticketBooking();
		
	}
}
	