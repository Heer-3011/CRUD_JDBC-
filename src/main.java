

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

        System.out.println("Connecting to database...");

        // 2. Establish the connection
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
            	System.out.println("Menu \n\t 1.Connection \n\t 2.View Data \n\t 3.Insert data \n\t 4.Delete Data");
            	Scanner sc=new Scanner(System.in);
            	System.out.println("Enter your choice:");
            	int choice =sc.nextInt();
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
            		System.out.println("Enter name:");
            		String name=sc.nextLine(); 
            		System.out.println("Enter email:");
            		String email=sc.nextLine(); 
            		String query ="Insert into users(id,name,email) values(?,?,?)";
            		PreparedStatement pstmt = conn.prepareStatement(query);
            		pstmt.setInt(1,id);
            		pstmt.setString(2, name);
            		pstmt.setString(3, email);
            		
            		int inserted = pstmt.executeUpdate();
                    System.out.println("\nSuccess! Rows added to database: " + inserted);
                    
                    break;
            		
            	default:
            		System.out.println("Invalid choice "); 
                }
                
            }
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}
