import java.sql.*;
public class StudentDao{
    public static void addStudent(Student s)throws Exception{
        String query="insert into Student values(?,?,?,?)";
        Connection con=DBConnection.getConnection();
        PreparedStatement pst=con.prepareStatement(query);
        pst.setInt(1,s.getStudent_id());
        pst.setString(2,s.getStudent_name());
        pst.setString(3,s.getBranch());
        pst.setInt(4, s.getBooksCount());
        int count=pst.executeUpdate();
        if(count>0){
            System.out.println("student is added sucessfully!");

        }
        pst.close();
        con.close();
    }
    public static void viewStudents()throws Exception{
        String query="select * from Student";
        Connection con=DBConnection.getConnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(query);
        while(rs.next()){
            System.out.println(rs.getInt(1)+" "+rs.getString(2)
        +rs.getString(3)+" "+rs.getInt(4));
        }
        st.close();
        con.close();
    }
     public static void searchStudent(int id)throws Exception{
        String query="select * from Student where student_id=?";
        Connection con=DBConnection.getConnection();
        PreparedStatement pst=con.prepareStatement(query);
        pst.setInt(1,id);
        ResultSet rs = pst.executeQuery();

        if(rs.next()) {

            System.out.println("Student ID   : " + rs.getInt("student_id"));
            System.out.println("Name         : " + rs.getString("student_name"));
            System.out.println("Branch       : " + rs.getString("branch"));
            System.out.println("Books Issued : " + rs.getInt("book_count"));

        } else {

            System.out.println("Student not found");

        }
        pst.close();
        con.close();
    }
     public static void updateStudent(Student s)throws Exception{
        String query="UPDATE Student SET student_name=?, branch=? WHERE student_id=?";
        Connection con=DBConnection.getConnection();
        PreparedStatement pst=con.prepareStatement(query);
        pst.setInt(1,s.getStudent_id());
        pst.setString(2,s.getStudent_name());
        pst.setString(3,s.getBranch());

        int count=pst.executeUpdate();
        if(count>0){
            System.out.println("student is updated sucessfully!");
        }
        pst.close();
        con.close();
    }
    public static void deleteStudent(int id)throws Exception{
        String query="delete from Student where student_id=?";
        Connection con=DBConnection.getConnection();
        PreparedStatement pst=con.prepareStatement(query);
        pst.setInt(1,id);
        

        int count=pst.executeUpdate();
        if(count>0){
            System.out.println("student is deleted sucessfully!");
        }
        pst.close();
        con.close();
    }

}