package App.repository;

import App.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class NoteRepository {

    public boolean saveNote(int userId, String textnote) {
        String sql = "INSERT INTO notes (user_id, textnote) VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);     // koppla till user
            statement.setString(2, textnote); // själva noten

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void getNotes(int userId) {

        String sql = "SELECT id, textnote FROM notes WHERE user_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            ResultSet rs = statement.executeQuery();
            System.out.println("================================");
            System.out.println("             NOTES");
            System.out.println("================================");


            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("textnote"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean deleteNote(int noteId, int userId) {

        String sql = "DELETE FROM notes WHERE id = ? AND user_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, noteId);
            statement.setInt(2, userId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateNote(int noteId, int userId, String newTextnote) {

        String sql = "UPDATE notes SET textnote = ? WHERE id = ? AND user_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, newTextnote);
            statement.setInt(2, noteId);
            statement.setInt(3, userId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public void getAllNotes() {

        String sql = "SELECT id, user_id, textnote FROM notes";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            ResultSet rs = statement.executeQuery();

            System.out.println("================================");
            System.out.println("           ALL NOTES");
            System.out.println("================================");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                " | User: " + rs.getInt("user_id") +
                                " | Note: " + rs.getString("textnote")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean deleteAnyNote(int noteId) {

        String sql = "DELETE FROM notes WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, noteId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}