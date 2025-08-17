import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insert_book {
        public static void main(String[] args) throws Exception{
            String sql="insert into book values(10,'Night','Elie Wiesel'),(11,'Speak','Laurie'),(12,'Beloved','Toni Morrison'),(13,'Animal Farm','George Orwell')";
            String url="jdbc:mysql://localhost:3306/library";
            String user="root";
            String pw="Rashmitha@123";
            Connection con = DriverManager.getConnection(url,user,pw);
            Statement st=con.createStatement();
            int rs= st.executeUpdate(sql);
            System.out.println("successfully inserted"+" "+rs);
        }
    }



