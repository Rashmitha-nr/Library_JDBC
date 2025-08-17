import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insert_user {
    public static void main(String[] args) throws Exception{
        String sql="insert into user values(1,'Rashmitha','8951253830'),(2,'Akshay','7856492376'),(3,'Nayana','8378789374'),(4,'Harshi','9536376362')";
        String url="jdbc:mysql://localhost:3306/library";
        String user="root";
        String pw="Rashmitha@123";
        Connection con = DriverManager.getConnection(url,user,pw);
        Statement st=con.createStatement();
        int rs= st.executeUpdate(sql);
        System.out.println("successfully inserted"+" "+rs);
    }
}

