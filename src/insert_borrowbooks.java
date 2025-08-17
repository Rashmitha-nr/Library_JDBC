import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insert_borrowbooks {
        public static void main(String[] args) throws Exception{
            String sql="insert into borrow_book values(1,11,'2025-7-25','2025-8-7'),(2,13,'2025-7-26','2025-8-10')";
            String url="jdbc:mysql://localhost:3306/library";
            String user="root";
            String pw="Rashmitha@123";
            Connection con = DriverManager.getConnection(url,user,pw);
            Statement st=con.createStatement();
            int rs= st.executeUpdate(sql);
            System.out.println("successfully inserted"+" "+rs);
        }
    }



