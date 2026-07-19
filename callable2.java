import java.sql.*;
public class callable2{
    static String url = "jdbc:mysql://localhost:3306/mydb";
    static String un = "root";
    static String pwd = "root";
    public static void main(String args[]){
        try 
        {
            Connection conn = DriverManager.getConnection(url, un, pwd);
            CallableStatement cs = conn.prepareCall("{call getFullName(?)}");
            cs.setInt(1,2);
            cs.execute();
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                String fName = rs.getString(2);
                String lName = rs.getString(3);
                System.out.println("Name: " +fName+" "+lName);
            } else {
                System.out.println("No name found with given ID");
            }
        } 
        catch (Exception e) 
        {
            // TODO: handle exception
            System.out.println(e);
        }
    }
}