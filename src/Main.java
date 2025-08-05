
import java.sql.ResultSet; // ✅ Correct import

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Main {
    public static void main(String[] args) throws ClassNotFoundException{
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "Rodesh";
        String query ="Select * from employees;";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");// load all the driver
            System.out.println("✅ MySQL JDBC Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver not found: " + e.getMessage());
        }
        //we insert connection on try catch because it occure sql exception
        try{
            Connection con = DriverManager.getConnection(url, username, password);
            // connection is an interface , getconnection is an method, con is reference not instance)  it store the return connection

            Statement stmt = con.createStatement(); //it create statement
           ResultSet rs =  stmt.executeQuery(query);
           while(rs.next())
           {
               int id = rs.getInt("id");
               String name = rs.getString("name");
               String job_title = rs.getString("job_title");
               double salary = rs.getDouble("Salary");


               System.out.println();
               System.out.println("=================");
               System.out.println("ID: "+id);
               System.out.println("Name: "+name);
               System.out.println("job_title: "+job_title);
               System.out.println("Salary: "+salary);


           }

           //Connection closeing
            rs.close();
           stmt.close();
           con.close();

            System.out.println();
            System.out.println("connection close succesfully");
        }catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }


    }
}



