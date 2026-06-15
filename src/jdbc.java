import java.sql.*;
import java.util.concurrent.Callable;

public class jdbc {
    public static void main(String[] args) throws Exception{


        String url = "jdbc:postgresql://localhost:5432/employee";
        String user = "postgres";
        String Password = "Chandu@2003";
        String query = "select * from employee";
        Connection con =  DriverManager.getConnection(url,user,Password);
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while(rs.next()){
            String result = rs.getInt(1)+" "+rs.getString(2);
            System.out.println(result);
        }
        con.close();

    }
}
