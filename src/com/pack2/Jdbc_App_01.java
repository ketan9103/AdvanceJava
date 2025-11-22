package com.pack2;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;	
import java.sql.ResultSet;

public class Jdbc_App_01 {
	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.OracleDriver");

			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "ket");

			Statement stm = con.createStatement();

			ResultSet rs = stm.executeQuery("select * from Product52");

			while (rs.next()) {
				System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + rs.getInt(4));
			}
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}