package JDBC_tut;

import java.sql.*;

public class TestConnection {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // 1. load driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jdbc_db";
        String user = "root";
        String pass = "pass@123";

        // 2.create connection
        Connection con = DriverManager.getConnection(url,user,pass);

        //3. create statement
        Statement st = con.createStatement();
        ResultSet set = st.executeQuery("SELECT * from student");

        while(set.next()){
            System.out.println(set.getInt(1)+", "+set.getString(2)+", "+set.getString(3)+", "+set.getInt(4));
        }
        con.close();
    }
}
