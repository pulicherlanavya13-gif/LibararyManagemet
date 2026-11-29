public class Main {

    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();
        Book b1 = new Book(101, "Java Programming", "James Gosling", 5);
        Book b2 = new Book(102, "Python Programming", "Guido van Rossum", 3);
        Book b3 = new Book(103, "DBMS", "Korth", 4);
        Book b4 = new Book(104, "Data Structures", "Mark Allen", 0);
        dao.insertBook(b1);
        dao.insertBook(b2);
        dao.insertBook(b3);
        dao.insertBook(b4);
        StudentMember s1 = new StudentMember(201, "Navya");
        FacultyMember f1 = new FacultyMember(202, "Rahul");
        dao.registerMember(s1);
        dao.registerMember(f1);
        dao.displayBooks();
        dao.searchBook(101);
        dao.issueBook(101);
        dao.displayAvailableBooks();
        dao.returnBook(101);
        dao.displayAvailableBooks();
        LibraryMember m1 = s1;
        LibraryMember m2 = f1;
        System.out.println("\nBorrow Limits:");
        System.out.println("Student Borrow Limit: " + m1.calculateBorrowLimit());
        System.out.println("Faculty Borrow Limit: " + m2.calculateBorrowLimit());
    }
}