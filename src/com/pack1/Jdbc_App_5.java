package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;

public class Jdbc_App_5
{
   String driver="oracle.jdbc.OracleDriver";
   String DBurl="jdbc:oracle:thin:@localhost:1521:xe";
   String DBuname="system";
   String DBpwd="ketan";
   
   String sqlQuery1="select * from ";
   String sqlQuery2="select * from employee where eid='101'";
   String sqlQuery3="update employee set esal=30000 where eid='101'";
   String sqlQuery4="delete from employee where eid='202'";    
   
   Scanner sc=new Scanner(System.in);
   
   Connection connect()
   {
       Connection con=null;
       try
       {
           Class.forName(driver);
           con=DriverManager.getConnection(DBurl, DBuname, DBpwd);
           System.out.println("Connection Created\n");
       }
       catch(Exception e)
       {
           e.printStackTrace();
       }
       return con;        
   }
   void meth1()
   {
       System.out.println("Reteriving the data from Employee table\n");
       Connection con=connect();        
       try
       {
           Statement stm=con.createStatement();
           System.out.println("Enter the table name");
           ResultSet rs=stm.executeQuery(sqlQuery1.concat(sc.nextLine()));
           while(rs.next())
           {
               System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5) );
           }
       }
       catch(Exception e)
       {
           e.printStackTrace();
       }    
   }
   void meth2()
   {
       System.out.println("Inserting the data into Employee table\n");
       Connection con=connect();        
       try
       {
           Statement stm=con.createStatement();
           
           System.out.println("Enter Employee Id");
           String empId=sc.nextLine();
           
           System.out.println("Enter Employee First Name");
           String empFname=sc.nextLine();
           
           System.out.println("Enter Employee Last Name");
           String empLname=sc.nextLine();
           
           System.out.println("Enter Employee Salary");
           int empEsal=Integer.parseInt(sc.nextLine());
           
           System.out.println("Enter Employee Address");
           String empEadd=sc.nextLine();
           
           int rowCount=stm.executeUpdate("insert into employee values('"+empId+"','"+empFname+"','"+empLname+"',"+empEsal+",'"+empEadd+"')");
           if(rowCount==1)
           {
               System.out.println("Data Inserted");
               System.out.println("Do you want to view the table (yes/no)");
               String choice=sc.nextLine().toLowerCase();
               if("yes".equals(choice))
                   meth1();
               else
               {
                   System.out.println("Thank you see you soon :)");
                   System.exit(0);
               }            
           }
           else
           {
               System.out.println("Data NOT Inserted");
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
   void meth3()
   {
       System.out.println("Reteriving specific data basing on EmpId");
       Connection con=connect();        
       try
       {
           Statement stm=con.createStatement();
           System.out.println("Enter empid");
           String Empid=sc.nextLine();
           ResultSet rs=stm.executeQuery("select * from employee where eid='"+Empid+"'");
           if(rs.next())
           {
               System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5) );
           }
           else
           {
               System.out.println("There is NO record with "+Empid);
           }            
       }
       catch(Exception e)
       {
           e.printStackTrace();
       }        
   }
   void meth4()
   {
       System.out.println("Updating the data in Employee table");
       Connection con=connect();    
       try
       {
           Statement stm=con.createStatement();
           System.out.println("Enter Employee Id to modify the salary");
           String EmpId=sc.nextLine();
           System.out.println("Enter modified salary for "+EmpId);
           int Empsal=Integer.parseInt(sc.nextLine());
           int rowCount=stm.executeUpdate("update employee set esal="+Empsal+" where eid='"+EmpId+"'");
           if(rowCount==1)
           {
               System.out.println("Data Updated");
               System.out.println("Do you want to view the table (yes/no)");
               String choice=sc.nextLine().toLowerCase();
               if("yes".equals(choice))
                   meth1();
               else
               {
                   System.out.println("Thank you see you soon :)");
                   System.exit(0);
               }            
           }
           else
           {
               System.out.println("Data NOT Modified");
           }
       }
       catch(Exception e)
       {
           e.printStackTrace();
       }
   }
   void meth5()
   {
       System.out.println("Deleting the data from Employee table");
       Connection con=connect();
       try
       {
           Statement stm=con.createStatement();
           System.out.println("Enter Employee Id to delete");
           String EmpId=sc.nextLine();
           int rowCount=stm.executeUpdate("delete from employee where eid='"+EmpId+"'");
           if(rowCount==1)
               System.out.println("Data Deleted");
           else
           {
               System.out.println("NO record found with "+EmpId);
           }
       }
       catch(Exception e)
       {
           e.printStackTrace();
       }                
   }    
   public static void main(String[] args)
   {
	   Jdbc_App_5 obj=new Jdbc_App_5();    
       obj.meth1();
       //obj.meth2();
       //obj.meth3();
       //obj.meth4();
       //obj.meth5();
   }  
}

