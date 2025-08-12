package callablestatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class CallableStatementExample {
   public static void main(String args[]) throws SQLException {
      //Registering the Driver
      DriverManager.registerDriver(new com.mysql.jdbc.Driver());
 
      //Getting the connection
      String mysqlUrl = "jdbc:mysql://localhost/java_selenium";
      Connection con = DriverManager.getConnection(mysqlUrl, "root", "Rajinipapa@143");
      System.out.println("Connection established......");
	  //Preparing a CallableStateement
      CallableStatement cstmt = con.prepareCall("{call myProcedure(?, ?, ?)}");
 
      cstmt.setString(1, "Harry");
      cstmt.setInt(2, 2000);
      cstmt.setString(3, "Mumabi");
 
      cstmt.setString(1, "Tom");
      cstmt.setInt(2, 6000);
      cstmt.setString(3, "Gujarat");
 
      cstmt.setString(1, "Potter");
      cstmt.setInt(2, 1000);
      cstmt.setString(3, "Mumbai");
 
      cstmt.execute();
      System.out.println("Rows inserted ....");
   }
}