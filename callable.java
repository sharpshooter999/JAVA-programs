import java.sql.*;
public class callable
{
     static String url = "jdbc:mysql://localhost:3306/mydb";
    static String un = "root";
    static String pwd = "";
    public static void main(String args[])
    {
        try 
        {
            Connection conn = DriverManager.getConnection(url, un, pwd);
            String createProcedureSQL = "CREATE PROCEDURE getFullName(IN myId INT) " +
                "BEGIN " +
                "SELECT * FROM mytable WHERE id = myId; " +
                "END";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(createProcedureSQL);
            System.out.println("Stored procedure created successfully!");
        } catch (Exception e) 
        {
            // TODO: handle exception
            System.out.println(e);
        }
    }
}
    

