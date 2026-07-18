import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        StudentDao studentDao = new StudentDao();
        BookDao bookDao = new BookDao();

        while (true) {

            System.out.println("\n========== Library Management System ==========");
            System.out.println("1. Student Management");
            System.out.println("2. Book Management");
            System.out.println("3. Library Operations");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    while(true) {

                        System.out.println("\n------ Student Management ------");
                        System.out.println("1. Add Student");
                        System.out.println("2. View Students");
                        System.out.println("3. Search Student");
                        System.out.println("4. Update Student");
                        System.out.println("5. Delete Student");
                        System.out.println("6. Back");
                        System.out.print("Enter your choice: ");

                        int studentChoice = sc.nextInt();

                        switch(studentChoice) {

                            case 1:
                                System.out.print("Enter Student ID: ");
                                int id = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter Student Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter Branch: ");
                                String branch = sc.nextLine();

                                Student s = new Student(id,name,branch);
                                studentDao.addStudent(s);
                                break;

                            case 2:
                                studentDao.viewStudents();
                                break;

                            case 3:
                                System.out.print("Enter Student ID: ");
                                id = sc.nextInt();

                                studentDao.searchStudent(id);
                                break;

                            case 4:
                                System.out.print("Enter Student ID: ");
                                id = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter New Name: ");
                                name = sc.nextLine();

                                System.out.print("Enter New Branch: ");
                                branch = sc.nextLine();

                                Student update = new Student(id,name,branch);
                                studentDao.updateStudent(update);
                                break;

                            case 5:
                                System.out.print("Enter Student ID: ");
                                id = sc.nextInt();

                                studentDao.deleteStudent(id);
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                        if(studentChoice==6)
                            break;
                    }
                    break;


                case 2:
                    while(true) {

                        System.out.println("\n------ Book Management ------");
                        System.out.println("1. Add Book");
                        System.out.println("2. View Books");
                        System.out.println("3. Search Book");
                        System.out.println("4. Update Book");
                        System.out.println("5. Delete Book");
                        System.out.println("6. Back");
                        System.out.print("Enter your choice: ");

                        int bookChoice = sc.nextInt();

                        switch(bookChoice) {

                            case 1:
                                System.out.print("Enter Book ID: ");
                                int book_id = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter Book Name: ");
                                String book_name = sc.nextLine();

                                System.out.print("Enter Author Name: ");
                                String author_name = sc.nextLine();

                                Book b = new Book(
                                    book_id,
                                    book_name,
                                    author_name,
                                    false,
                                    null
                                );

                                bookDao.addBook(b);
                                break;


                            case 2:
                                bookDao.viewBooks();
                                break;


                            case 3:
                                System.out.print("Enter Book ID: ");
                                int search_id = sc.nextInt();

                                bookDao.searchBook(search_id);
                                break;


                            case 4:
                                System.out.print("Enter Book ID: ");
                                int update_id = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter New Book Name: ");
                                String newName = sc.nextLine();

                                System.out.print("Enter New Author Name: ");
                                String newAuthor = sc.nextLine();

                                Book updateBook = new Book(
                                    update_id,
                                    newName,
                                    newAuthor,
                                    false,
                                    null
                                );

                                bookDao.updateBook(updateBook,update_id);
                                break;


                            case 5:
                                System.out.print("Enter Book ID: ");
                                int delete_id = sc.nextInt();

                                bookDao.deleteBook(delete_id);
                                break;


                            case 6:
                                break;


                            default:
                                System.out.println("Invalid Choice");
                        }

                        if(bookChoice==6)
                            break;
                    }
                    break;


                case 3:
                    while(true) {

                        System.out.println("\n------ Library Operations ------");
                        System.out.println("1. Issue Book");
                        System.out.println("2. Return Book");
                        System.out.println("3. Back");
                        System.out.print("Enter your choice: ");

                        int libraryChoice = sc.nextInt();
                        LibraryDao libraryDao=new LibraryDao();
                       switch(libraryChoice) {

                            case 1:

                                System.out.println("Issue Book");

                                System.out.print("Enter Student ID: ");
                                int studentId = sc.nextInt();

                                System.out.print("Enter Book ID: ");
                                int bookId = sc.nextInt();

                                libraryDao.issueBook(studentId, bookId);

                                break;

                            case 2:

                                System.out.println("Return Book");

                                System.out.print("Enter Book ID: ");
                                bookId = sc.nextInt();

                                libraryDao.returnBook(bookId);

                                break;

                            case 3:

                                break;

                            default:

                                System.out.println("Invalid Choice");
}
                        if(libraryChoice==3)
                            break;
                    }
                    break;


                case 4:
                    System.out.println("Thank you for using Library Management System");
                    sc.close();
                    System.exit(0);


                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}