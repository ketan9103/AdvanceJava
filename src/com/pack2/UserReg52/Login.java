package com.pack2.UserReg52;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {
	public static void login() {
		try {
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "ket");
			Scanner sc = new Scanner(System.in);

			PreparedStatement ps1 = con.prepareStatement("select * from UserReg52 where uname=? AND pword=?");
			PreparedStatement ps2 = con.prepareStatement("select * from UserReg52 where uname=?");
			PreparedStatement ps3 = con.prepareStatement("update UserReg52 set addr=?,mid=?,phno=? where uname=?");

			System.out.println("Enter user name");
			String uname = sc.nextLine();
			System.out.println("Enter password");
			String pwd = sc.nextLine();
			ps1.setString(1, uname);
			ps1.setString(2, pwd);
			ResultSet rs = ps1.executeQuery();

			if (rs.next()) {
				System.out.println("Login successful. Welcome " + rs.getString("fname") + "!");
				while (true) {
					
					System.out.println("Profile");
					
					System.out.println("Enter your choice" + "\n1.View Profile" + "\n2.Edit Profile" + "\n3.Logout");

					System.out.println("Enter your Choice");
					int key = Integer.parseInt(sc.nextLine());

					switch (key) {
					case 1:
						System.out.println("====== View Profile ======");
						ps2.setString(1, uname);
						ResultSet rs2 = ps2.executeQuery();
						if (rs2.next()) {
							System.out.println(rs.getString("uname")+ "\t" + rs2.getString("pword")+ "\t" + rs2.getString("Fname")+ "\t"
									+ rs2.getString("lname")+ "\t" + rs2.getString("addr")+ "\t" + rs2.getString("mid")+ "\t" + rs2.getString("phno"));
						}
						break;
					case 2:
						System.out.println("====== Edit Profile ======");
						ps2.setString(1, uname);

						ResultSet rs3 = ps2.executeQuery();
						System.out.println("Old Address= " + rs3.getString(5));
						System.out.println("Enter new Address= ");
						String nadd = sc.nextLine();

						System.out.println("Old mail Id= " + rs3.getString(6));
						System.out.println("Enter new mail Id= ");
						String nmid = sc.nextLine();

						System.out.println("Old phno= " + rs3.getString(7));
						System.out.println("Enter new phno= ");
						String nphno = sc.nextLine();

						ps3.setString(1, nadd);
						ps3.setString(2, nmid);
						ps3.setString(3, nphno);
						ps3.setString(4, uname);

						int k = ps3.executeUpdate();
						if (k > 0) {
							System.out.println("Updated Succesfully...");
						} else {
							System.out.println("Failed...");
						}
						break;
					case 3:
						System.out.println("Thank You visit again...");
						return;

					default:
						System.out.println("Invalid Choice");
						break;
					}
				}
				
			}
			else
			{
				System.out.println("Login Failed...");
			}
			sc.close();
			con.close();
		}

		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
