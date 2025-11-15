import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAO {

    // Add contact
    public void addContact(String name, String phone, String email) {
        String sql = "INSERT INTO contacts(name, phone, email) VALUES(?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, email);
            pstmt.executeUpdate();
            System.out.println("Contact Added!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all contacts
    public List<String> getAllContacts() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM contacts";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String contact = rs.getInt("id") + ". " +
                                 rs.getString("name") + " | " +
                                 rs.getString("phone") + " | " +
                                 rs.getString("email");
                list.add(contact);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update contact
    public void updateContact(int id, String name, String phone, String email) {
        String sql = "UPDATE contacts SET name=?, phone=?, email=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, email);
            pstmt.setInt(4, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Contact Updated!");
            } else {
                System.out.println("No contact found with ID " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete contact
    public void deleteContact(int id) {
        String sql = "DELETE FROM contacts WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Contact Deleted!");
            } else {
                System.out.println("No contact found with ID " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
