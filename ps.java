import java.beans.Statement;
import java.sql.*;
public class ps{
    static String url = "jdbc:mysql://localhost:3306/mydb";
    static String un = "root";
    static String pwd = "root";
    public static void main(String args[]){
        try {
            Connection conn = DriverManager.getConnection(url, un, pwd);
            PreparedStatement ps = conn.prepareStatement
            ("insert into mytable values (?,?,?)");
            ps.setInt(1, 2);
            ps.setString(2, "Keyur");
            ps.setString(3, "Patel");
            int i = ps.executeUpdate();
            System.out.println( i +" line affected ");
        }
        catch (SQLException e) {
            System.out.println(e);  
        }
    }
}
