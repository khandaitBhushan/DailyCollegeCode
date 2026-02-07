package JDBC_tut;

import com.mysql.cj.xdevapi.PreparableStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UsePrepatedStatement {
    public static void main(String[] args)throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc_db",
                "root",
                "pass@123"
        );
        String query = "insert into Employee(name,salary)values(?,?),(?,?)";

        PreparedStatement st = con.prepareStatement(query);
        Scanner sc = new Scanner(System.in);

        st.setString(1, sc.nextLine());
        st.setDouble(2,sc.nextDouble());
        sc.nextLine();
        System.out.println("second:");
        st.setString(3, sc.nextLine());
        st.setDouble(4,sc.nextDouble());
        int affectedRows = st.executeUpdate();
        System.out.println("Affected rows : "+affectedRows);
        sc.close();
        con.close();
    }
}
