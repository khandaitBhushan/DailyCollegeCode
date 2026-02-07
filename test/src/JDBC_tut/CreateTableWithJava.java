package JDBC_tut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class CreateTableWithJava {
    public static void main(String[] args)throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_db",
                "root",
                "pass@123");

        Statement st = con.createStatement();
        int executed = st.executeUpdate("create table Employee(id int primary key auto_increment,name varchar(50),salary double)");
        int insertedData = st.executeUpdate("insert into Employee(name,salary)values ('Tony',50000.00),('Rony',5000.00),('Jony',15000.00)");
        System.out.println("Employee table creation status : "+executed);
        System.out.println("Date inserted and row affected : "+insertedData);

        System.out.println("Now Get inserted data ");

        ResultSet set = st.executeQuery("select * from Employee");
        while (set.next()){
            System.out.println(set.getInt(1)+", "+set.getString(2)+", "+ set.getDouble(3));
        }
        con.close();
    }
}
