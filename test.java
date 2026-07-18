import java.sql.*;
class test{
    public static void main(String[] args)throws Exception{
        Connection con=DBConnection.getConnection();
        System.out.println("connected");

    }
}