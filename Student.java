import java.util.*;
class Student{
    private int student_id;
    private String student_name;
    private String branch;
    private int books_count;
    
    Student( int student_id,String student_name,String branch){
        this.student_id=student_id;
        this.student_name=student_name;
        this.branch=branch;
        this.books_count=0;
    }
    public int getStudent_id() {
        return student_id;
    }


    public String getStudent_name() {
        return student_name;
    }


    public String getBranch() {
        return branch;
    }

    public int getBooksCount() {
        return books_count;
    }

    public void setBook_count(int book_count) {
        this.books_count = book_count;
    }

}