import java.sql.*;

public class BookDao {


    // Add Book
    public static void addBook(Book b) throws Exception {

        String query = "INSERT INTO Book VALUES(?,?,?,?,?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);


        pst.setInt(1, b.getBook_id());
        pst.setString(2, b.getBook_name());
        pst.setString(3, b.getAuthor_name());
        pst.setBoolean(4, b.getIssued());


        // Initially book is not issued
        if(b.getStudent_id() == null) {
            pst.setNull(5, Types.INTEGER);
        }
        else {
            pst.setInt(5, b.getStudent_id());
        }


        int count = pst.executeUpdate();
        if(count > 0) {
            System.out.println("Book added successfully!");
        }

        pst.close();
        con.close();

    }



    // View all Books
    public static void viewBooks() throws Exception {


        String query = "SELECT * FROM Book";
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);



        while(rs.next()) {
            System.out.println("-------------------------");

            System.out.println("Book ID      : " + rs.getInt("book_id"));
            System.out.println("Book Name    : " + rs.getString("book_name"));
            System.out.println("Author Name  : " + rs.getString("author_name"));
            System.out.println("Issued       : " + rs.getBoolean("issued"));
            System.out.println("Student ID   : " + rs.getObject("student_id"));

        }


        rs.close();
        st.close();
        con.close();

    }



    // Search Book
    public static void searchBook(int id) throws Exception {


        String query = "SELECT * FROM Book WHERE book_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1,id);
        ResultSet rs = pst.executeQuery();


        if(rs.next()) {

            System.out.println("Book ID      : " + rs.getInt("book_id"));
            System.out.println("Book Name    : " + rs.getString("book_name"));
            System.out.println("Author Name  : " + rs.getString("author_name"));
            System.out.println("Issued       : " + rs.getBoolean("issued"));
            System.out.println("Student ID   : " + rs.getObject("student_id"));


        }
        else {
            System.out.println("Book not found");
        }

        rs.close();
        pst.close();
        con.close();

    }



    // Update Book
    public static void updateBook(Book b, int id) throws Exception {


        String query =
        "UPDATE Book SET book_name=?, author_name=?, issued=? WHERE book_id=?";

        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);


        pst.setString(1, b.getBook_name());
        pst.setString(2, b.getAuthor_name());
        pst.setBoolean(3, b.getIssued());
        pst.setInt(4,id);


        int count = pst.executeUpdate();
        if(count > 0) {
            System.out.println("Book updated successfully!");
        }
        else {
            System.out.println("Book not found");
        }

        pst.close();
        con.close();

    }




    // Delete Book
    public static void deleteBook(int id) throws Exception {
        String query = "DELETE FROM Book WHERE book_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1,id);

        int count = pst.executeUpdate();

        if(count > 0) {
            System.out.println("Book deleted successfully!");
        }
        else {
            System.out.println("Book not found");
        }

        pst.close();
        con.close();

    }

}