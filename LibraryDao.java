import java.sql.*;

public class LibraryDao {

    public static void issueBook(int studentId, int bookId) throws Exception {

        Connection con = DBConnection.getConnection();

        // Check student exists
        String studentQuery = "SELECT book_count FROM Student WHERE student_id=?";
        PreparedStatement pst = con.prepareStatement(studentQuery);
        pst.setInt(1, studentId);

        ResultSet rs = pst.executeQuery();

        if (!rs.next()) {
            System.out.println("Student not found.");
            rs.close();
            pst.close();
            con.close();
            return;
        }

        int bookCount = rs.getInt("book_count");
        rs.close();
        pst.close();

        // Check book limit
        if (bookCount >= 4) {
            System.out.println("Student cannot issue more than 4 books.");
            con.close();
            return;
        }

        // Check book exists
        String bookQuery = "SELECT issued FROM Book WHERE book_id=?";
        pst = con.prepareStatement(bookQuery);
        pst.setInt(1, bookId);

        rs = pst.executeQuery();

        if (!rs.next()) {
            System.out.println("Book not found.");
            rs.close();
            pst.close();
            con.close();
            return;
        }

        boolean issued = rs.getBoolean("issued");
        rs.close();
        pst.close();

        // Check whether already issued
        if (issued) {
            System.out.println("Book is already issued.");
            con.close();
            return;
        }

        // Issue the book
        String issueQuery =
                "UPDATE Book SET issued=?, student_id=? WHERE book_id=?";

        pst = con.prepareStatement(issueQuery);

        pst.setBoolean(1, true);
        pst.setInt(2, studentId);
        pst.setInt(3, bookId);

        pst.executeUpdate();
        pst.close();

        // Increase student's book count
        String updateStudent =
                "UPDATE Student SET book_count=book_count+1 WHERE student_id=?";

        pst = con.prepareStatement(updateStudent);

        pst.setInt(1, studentId);

        pst.executeUpdate();

        pst.close();
        con.close();

        System.out.println("Book issued successfully.");
    }
    public static void returnBook(int bookId) throws Exception {

    Connection con = DBConnection.getConnection();

    // Check if book exists
    String query = "SELECT issued, student_id FROM Book WHERE book_id=?";
    PreparedStatement pst = con.prepareStatement(query);

    pst.setInt(1, bookId);

    ResultSet rs = pst.executeQuery();

    if (!rs.next()) {
        System.out.println("Book not found.");
        rs.close();
        pst.close();
        con.close();
        return;
    }

    boolean issued = rs.getBoolean("issued");
    Integer studentId = (Integer) rs.getObject("student_id");

    rs.close();
    pst.close();

    // Check whether the book is already available
    if (!issued) {
        System.out.println("Book is already available.");
        con.close();
        return;
    }

    // Return the book
    query = "UPDATE Book SET issued=?, student_id=? WHERE book_id=?";
    pst = con.prepareStatement(query);

    pst.setBoolean(1, false);
    pst.setNull(2, Types.INTEGER);
    pst.setInt(3, bookId);

    pst.executeUpdate();
    pst.close();

    // Decrease student's book count
    query = "UPDATE Student SET book_count=book_count-1 WHERE student_id=?";
    pst = con.prepareStatement(query);

    pst.setInt(1, studentId);

    pst.executeUpdate();

    pst.close();
    con.close();

    System.out.println("Book returned successfully.");
}
}