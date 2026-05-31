package bg.tu_varna.sit.f24621727.task1.zad1.DB;

import bg.tu_varna.sit.f24621727.task1.zad1.Book;
import bg.tu_varna.sit.f24621727.task1.zad1.Genre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    public
    List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Book b = new Book(
                    rs.getString("title"),
                    rs.getString("author"),
                    Genre.valueOf(rs.getString("genre")),
                    rs.getString("cover"),
                    rs.getBoolean("available"),
                    rs.getString("description")
                );
                b.setId(rs.getLong("id"));
                books.add(b);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return books;
    }

    public void save(Book book) {
        String sql = "INSERT INTO books(title, author, genre, cover, available, description) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre().name());
            ps.setString(4, book.getCover());
            ps.setBoolean(5, book.isAvailable());
            ps.setString(6, book.getDescription());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) book.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void update(Book book) {
        String sql = "UPDATE books SET title=?, author=?, genre=?, cover=?, available=?, description=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre().name());
            ps.setString(4, book.getCover());
            ps.setBoolean(5, book.isAvailable());
            ps.setString(6, book.getDescription());
            ps.setLong(7, book.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(Long id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}