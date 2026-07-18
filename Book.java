public class Book {

    private int book_id;
    private String book_name;
    private String author_name;
    private boolean issued;
    private Integer student_id;


    public Book(int book_id, String book_name, String author_name,
                boolean issued, Integer student_id) {

        this.book_id = book_id;
        this.book_name = book_name;
        this.author_name = author_name;
        this.issued = issued;
        this.student_id = student_id;
    }


    public int getBook_id() {
        return book_id;
    }


    public String getBook_name() {
        return book_name;
    }


    public String getAuthor_name() {
        return author_name;
    }


    public boolean getIssued() {
        return issued;
    }


    public Integer getStudent_id() {
        return student_id;
    }
}