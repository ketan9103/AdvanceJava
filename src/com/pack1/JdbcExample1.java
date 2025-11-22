package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

class JdbcExample1 {
    public static void main(String[] args) { 
        try {
            
            Class.forName("oracle.jdbc.OracleDriver");  
            // Establish connection
            Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","ketan");
            Statement stmt = conn.createStatement();
            // Create table
            stmt.execute("CREATE TABLE rushi (id number(2) PRIMARY KEY, name VARCHAR2(50))");
            // Insert data
            stmt.execute("INSERT INTO rushi VALUES (1, 'Ketan Patil')");
            stmt.execute("INSERT INTO rushi VALUES (2, 'Bhavesh Patil')");
            // Query data from table
            System.out.println("Initial data in users table:");
            ResultSet rs = stmt.executeQuery("SELECT * FROM rushi");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name"));
            }
            // Update data
            stmt.execute("UPDATE rushi SET name='Dhiraj Patil' WHERE id = 1");
            // Delete data
            stmt.execute("DELETE FROM rushi WHERE id = 2");
            // Query updated data
            System.out.println("After changes, data in users table:");
            rs = stmt.executeQuery("SELECT * FROM rushi");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name"));
            }
            // Close resources
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
        	e.printStackTrace();
		}
    }
} 