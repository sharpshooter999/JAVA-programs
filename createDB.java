import java.sql.*;
public class createDB {
   static final String DB_URL = "jdbc:mysql://localhost:3306/";
   static final String USER = "root";
   static final String PASS = "root";

   public static void main(String[] args) {
      // Open a connection
      try(Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
         Statement stmt = conn.createStatement();    
      ) {            
         String sql = "create DATABASE mydb";
         stmt.executeUpdate(sql);
         System.out.println("Database created successfully..."); 
         String createTableQuery = "CREATE TABLE mydb.mytable (id INT PRIMARY KEY, fname VARCHAR(255), lname VARCHAR(255))";
         stmt.executeUpdate(createTableQuery);
         System.out.println("Table created successfully...");       
      } catch (SQLException e) {
         e.printStackTrace();
      } 
   }
}

