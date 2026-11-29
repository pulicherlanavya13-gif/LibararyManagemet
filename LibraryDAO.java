import java.sql.*;

public class LibraryDAO {

    public void insertBook(Book b) {

        String query = "INSERT INTO books VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getAvailableCopies());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Book Insert Error: " + e.getMessage());
        }
    }
    public void displayBooks() {

        String query = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Books ---");

            while (rs.next()) {

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));
                System.out.println("------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }
    public void searchBook(int bookId) {

        String query = "SELECT * FROM books WHERE bookId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nBook Details:");
                    System.out.println("Book ID: " + rs.getInt("bookId"));
                    System.out.println("Book Name: " + rs.getString("bookName"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Available Copies: " + rs.getInt("availableCopies"));

                } else {
                    System.out.println("Book not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }
    public void registerMember(LibraryMember m) {

        String query = "INSERT INTO members VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String type;

            if (m instanceof StudentMember) {
                type = "Student";
            } else if (m instanceof FacultyMember) {
                type = "Faculty";
            } else {
                type = "Member";
            }

            ps.setInt(1, m.getMemberId());
            ps.setString(2, m.getMemberName());
            ps.setString(3, type);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(type + " member registered successfully!");
                System.out.println("Borrow Limit: " + m.calculateBorrowLimit());
            }

        } catch (SQLException e) {
            System.out.println("Member Registration Error: " + e.getMessage());
        }
    }
    public void issueBook(int bookId) {

        String query = "UPDATE books SET availableCopies = availableCopies - 1 "
                     + "WHERE bookId=? AND availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not found or no copies available!");
            }

        } catch (SQLException e) {
            System.out.println("Issue Error: " + e.getMessage());
        }
    }
    public void returnBook(int bookId) {

        String query = "UPDATE books SET availableCopies = availableCopies + 1 "
                     + "WHERE bookId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            System.out.println("Return Error: " + e.getMessage());
        }
    }
    public void displayAvailableBooks() {

        String query = "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Available Books ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));
                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No books are currently available!");
            }

        } catch (SQLException e) {
            System.out.println("Available Books Error: " + e.getMessage());
        }
    }
}