package com.pack2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Jdbc_02_PreparedStatement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try (sc;) {
			try {
				Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "ket");
				PreparedStatement ps1 = con.prepareStatement("insert into BookDetails52 values (?,?,?,?,?)");

				PreparedStatement ps2 = con.prepareStatement("select * from BookDetails52");
				
				PreparedStatement ps3 = con.prepareStatement("select * from BookDetails52 where bcode=?");
				
				PreparedStatement ps4 = con.prepareStatement("update BookDetails52 set bname=?,bauthor=?,bprice=?,bqty=bqty+? where bcode=?");

				while (true) {
					System.out.println("******Choice******");
					System.out.println("\t1.AddBookDetails" + 
									 "\n\t2.ViewAllBookDetail" + 
									 "\n\t3.ViewBookByCode" +
									 "\n\t4.UpdateBookByBookCode(Price/Quntity)" + 
									 "\n\t5.DeleteBookByCode" + 
									 "\n\t6.exit");
					
					System.out.println("Enter Choice");
					int choice = Integer.parseInt(sc.nextLine());

					switch (choice) {
					case 1:
						System.out.println("Enter the Book Code");
						String bc = sc.nextLine();
						System.out.println("Enter the Book Name");
						String bn = sc.nextLine();
						System.out.println("Enter the Book Author");
						String ba = sc.nextLine();
						System.out.println("Enter the Book Price");
						float bp = Float.parseFloat(sc.nextLine());
						System.out.println("Enter the Book Qty");
						int bq = Integer.parseInt(sc.nextLine());

						ps1.setString(1, bc);
						ps1.setString(2, bn);
						ps1.setString(3, ba);
						ps1.setFloat(4, bp);
						ps1.setInt(5, bq);

						int k = ps1.executeUpdate();

						if (k > 0) {
							System.out.println("Book Details inserted Successfully...");
						}
						break;

					case 2:
						System.out.println("***** BookDetail52 *****");
						ResultSet rs = ps2.executeQuery();
						while (rs.next()) {
							System.out.println(rs.getString(1) + "\t" 
											+ rs.getString(2) + "\t" 
											+ rs.getString(3) + "\t"
											+rs.getFloat(4)+"\t"
											+rs.getInt(5));
						}
						break;
						
					case 3:
						System.out.println("Enter the Book Code");
						String bcode = sc.nextLine();
						ps3.setString(1, bcode);
						ResultSet rs3 = ps3.executeQuery();
						while (rs3.next()) {
							System.out.println(rs3.getString(1) + "\t" 
											+ rs3.getString(2) + "\t" 
											+ rs3.getString(3) + "\t"
											+ rs3.getFloat(4) + "\t"
											+ rs3.getInt(5));
						}
						break;
						
					case 4: 
						System.out.println("Enter the Book code to update details");
						String bcode2 = sc.nextLine();
						ps3.setString(1, bcode2);
						ResultSet rs4 = ps3.executeQuery();
						if(rs4.next()) {
							System.out.println("You selected book detail is ...");
							System.out.println(rs4.getString(1) + "\t" 
									+ rs4.getString(2) + "\t" 
									+ rs4.getString(3) + "\t"
									+ rs4.getFloat(4) + "\t"
									+ rs4.getInt(5));
							
							System.out.println("Old Book Name= "+rs4.getString(2));
							System.out.println("Enter new Book Name= ");
							String un = sc.nextLine();
							
							System.out.println("Old Book Author Name= "+rs4.getString(3));
							System.out.println("Enter new Author Name= ");
							String ua = sc.nextLine();
							
							System.out.println("Old Book Price= "+rs4.getFloat(4));
							System.out.println("Enter new price= ");							
							float up = Float.parseFloat(sc.nextLine());
							
							System.out.println("Old Book Qty= "+rs4.getInt(5));							
							System.out.println("Enter new Qty= ");
							int uq = Integer.parseInt(sc.nextLine());
							
							
							ps4.setString(1, un);
							ps4.setString(2, ua);
							ps4.setFloat(3, up);
							ps4.setInt(4, uq);
							ps4.setString(5, bcode2);
							
							int k2 = ps4.executeUpdate();
							if (k2>0){
								System.out.println("Book price and qty Updated...");
							}
							else {
								System.out.println("Invalid BookCode...");
							}	
						}
						
						break;
						
						
					case 5:
						System.out.println("Exiting");
						System.exit(0);

					default:
						System.out.println("Invalid Choice");
						break;
					}

				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

}
