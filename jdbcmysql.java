import java.sql.*;

public class jdbcmysql {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb"; // Replace with your database URL
        String username = "root"; // Replace with your database username
        String password = "root"; // Replace with your database password

        try {
            // Step 1: Load the JDBC driver
            Class.forName("com.cj.jdbc.Driver");

            // Step 2: Establish the connection
            Connection connection = DriverManager.getConnection(url, username, password);

            // Step 3: Create a statement
            Statement statement = connection.createStatement();

            // Step 4: Execute the query
            String query = "SELECT * FROM user";
            ResultSet resultSet = statement.executeQuery(query);

            // Step 5: Process the results
            while (resultSet.next()) {
                String name = resultSet.getString("username");
                String email = resultSet.getString("email");

                System.out.println(" username: " + name + ", email :" + email);
            }

            // Step 6: Close the resources
            resultSet.close();
            statement.close();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
