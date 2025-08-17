import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class user {
    public static void main(String[] args) throws Exception{
        String sql="create table User(userid int primary key,username varchar(20),number varchar(20));";
        String url="jdbc:mysql://localhost:3306/library";
        String user="root";
        String pw="Rashmitha@123";
        Connection con = DriverManager.getConnection(url,user,pw);
        Statement st=con.createStatement();
        int rs= st.executeUpdate(sql);
        System.out.println("successfully created"+" "+rs);
    }
}
