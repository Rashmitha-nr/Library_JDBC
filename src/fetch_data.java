import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class fetch_data {
    public static void main(String[] args) throws Exception {
        String sql = "select * from user";
        String url = "jdbc:mysql://localhost:3306/library";
        String user = "root";
        String pw = "Rashmitha@123";
        Connection con = DriverManager.getConnection(url, user, pw);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Integer id = rs.getInt(1);
            String name = rs.getString(2);
            String number = rs.getString(3);
            System.out.println(id + " " + name + " " + number);
        }
    }
}
