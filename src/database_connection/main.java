package database_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        // 1. Define your database credentials and URL 
        String url = "jdbc:mysql://localhost:3306/test";
        String user = "root";
        String password = "";

        // 2. Establish the connection
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
        	int choice;
            if (conn != null) {
            	do{
	            	System.out.println("AutoCommit Status: " + conn.getAutoCommit());
	            	System.out.println("Menu \n\t 1.Connection \n\t 2.View Data \n\t 3.Insert data \n\t 4.Delete Data \n\t 5.Update Data \n\t 6.Exit");
	            	Scanner sc=new Scanner(System.in);
	            	System.out.println("Enter your choice:");
	            	choice =sc.nextInt();
	            	switch(choice) {
	            	case 1:
	            		if (conn!=null) { 
	            			System.out.println("Connected to the database successfully!");
	            			break;
	            		}
	            	case 2:
	            		Statement stm=conn.createStatement();
	                    String query="SELECT * FROM users";
	                    Boolean res=stm.execute(query);
	                    ResultSet rs=stm.getResultSet();
	                    while(rs.next()) {
	                    	System.out.println(" "+rs.getInt(1)+"   "+rs.getString(2)+" "+rs.getString(3)+" ");
	                    } 
	                    break;
	                    
	            	case 3:
	            		System.out.println("Enter your following details\n");
	            		System.out.println("Enter ID:");
	            		int id=sc.nextInt();
	            		sc.nextLine();
	            		System.out.println("Enter name:");
	            		String name=sc.nextLine(); 
	            		System.out.println("Enter email:");
	            		String email=sc.nextLine(); 
	            		String query1 ="Insert into users(id,name,email) values(?,?,?)";
	            		PreparedStatement pstmt = conn.prepareStatement(query1);
	            		pstmt.setInt(1,id);
	            		pstmt.setString(2, name);
	            		pstmt.setString(3, email);
	            		
	            		int inserted = pstmt.executeUpdate(); 
	                    System.out.println("\nSuccess! Rows added to database: " + inserted);
	                    
	                    break;
	            	case 4: 
	            	    System.out.println("Enter id you want to delete:");
	            	    int id_d = sc.nextInt();
	
	            	    String delete_query = "DELETE FROM users WHERE id = ?";
	
	            	    PreparedStatement pstmt_d = conn.prepareStatement(delete_query);
	            	    pstmt_d.setInt(1, id_d);
	
	            	    int deleted = pstmt_d.executeUpdate();
	
	            	    if (deleted > 0) {
	            	        System.out.println("Successfully deleted " + deleted + " record");
	            	    } else {
	            	        System.out.println("No record found with ID: " + id_d);
	            	    }
	            	    break;
	            	    
	            	  case 5:
	            		System.out.println("Enter id you want to delete:");
	              	    int id_u = sc.nextInt();
	              	    sc.nextLine();
	              	    System.out.println("Enter updated name:");
		          		String u_name=sc.nextLine(); 
		          		System.out.println("Enter updated email:");
		          		String u_email=sc.nextLine();  
		          		String update_query = "UPDATE users SET name=? ,email= ? WHERE id =?"; 
	              	    
	              	    PreparedStatement pstmt_u = conn.prepareStatement(update_query);
	              	    pstmt_u.setString(1, u_name);
	              	    pstmt_u.setString(2, u_email);
	              	    pstmt_u.setInt(3, id_u);
	
	              	    int updated = pstmt_u.executeUpdate();
	
	              	    if (updated > 0) {
	              	        System.out.println("Successfully updated " + updated + " record");
	              	    } else {
	              	        System.out.println("No record found with ID: " + id_u);
	              	    }
	            		break;
//	            	default:
//	            		System.out.println("Invalid choice "); 
	                }
	            }
            	while(choice!=6);
            }
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        } 
    }
}
