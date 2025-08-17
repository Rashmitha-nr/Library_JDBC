import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class borrow_books {
        public static void main(String[] args) throws Exception{
            String sql="create table borrow_book(userid int,bookid int,issue_date date,due_date date,foreign key(userid) references user(userid),foreign key(bookid) references book(bookid));";
            String url="jdbc:mysql://localhost:3306/library";
            String user="root";
            String pw="Rashmitha@123";
            Connection con = DriverManager.getConnection(url,user,pw);
            Statement st=con.createStatement();
            int rs= st.executeUpdate(sql);
            System.out.println("successfully created"+" "+rs);
        }
    }


