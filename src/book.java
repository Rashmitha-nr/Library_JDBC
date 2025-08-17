import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class book {
    public static void main(String[] args) throws Exception{
        String sql="create table book(bookid int primary key,bookname varchar(50),author varchar(50));";
        String url="jdbc:mysql://localhost:3306/library";
        String user="root";
        String pw="Rashmitha@123";
        Connection con = DriverManager.getConnection(url,user,pw);
        Statement st=con.createStatement();
        int rs= st.executeUpdate(sql);
        System.out.println("successfully created"+" "+rs);
    }
}

