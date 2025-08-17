import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class fetch_data_borrowbook {
    public static void main(String[] args) throws  Exception {
        String sql = "select * from borrow_book";
        String url = "jdbc:mysql://localhost:3306/library";
        String user = "root";
        String pw = "Rashmitha@123";
        Connection con = DriverManager.getConnection(url, user, pw);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Integer user_id = rs.getInt(1);
            Integer book_id = rs.getInt(2);
            String issue_date = rs.getString(3);
            String due_date = rs.getString(4);

            System.out.println(user_id + " " + book_id + " " +issue_date+" "+due_date);
        }
    }
}



