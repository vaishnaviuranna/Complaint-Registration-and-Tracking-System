package database;

import java.sql.*;
import model.Complaint;

public class ComplaintDAO {

    // Register complaint
    public int add(Complaint c) throws SQLException {

        String sql = "INSERT INTO complaints (customer_name,email,mobile,category,description,complaint_date) VALUES(?,?,?,?,?,CURDATE())";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.name);
            ps.setString(2, c.email);
            ps.setString(3, c.mobile);
            ps.setString(4, c.category);
            ps.setString(5, c.description);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next())
                return rs.getInt(1);

            throw new SQLException("ID not generated");
        }
    }

    // Display complaints
    public void display(ResultSet rs) throws SQLException {

        if (!rs.next()) {
            System.out.println("No complaint found");
            return;
        }

        do {
            System.out.println("\nID: " + rs.getInt("complaint_id"));
            System.out.println("Name: " + rs.getString("customer_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Mobile: " + rs.getString("mobile"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println("Date: " + rs.getDate("complaint_date"));
            System.out.println("Status: " + rs.getString("status"));

        } while (rs.next());
    }

    // View all complaints
    public void all() throws SQLException {

        try (Connection con = DBConnection.connect();
             Statement st = con.createStatement()) {

            display(st.executeQuery("SELECT * FROM complaints"));
        }
    }

    // Search by ID
    public void search(int id) throws SQLException {

        String sql = "SELECT * FROM complaints WHERE complaint_id=?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            display(ps.executeQuery());
        }
    }

    // Search by name
    public void search(String name) throws SQLException {

        String sql = "SELECT * FROM complaints WHERE customer_name LIKE ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            display(ps.executeQuery());
        }
    }

    // Track complaint
    public void track(int id, String email) throws SQLException {

        String sql = "SELECT * FROM complaints WHERE complaint_id=? AND LOWER(email)=LOWER(?)";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, email);
            display(ps.executeQuery());
        }
    }

    // Update status
    public boolean update(int id, String status) throws SQLException {

        String sql = "UPDATE complaints SET status=? WHERE complaint_id=?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete complaint
    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM complaints WHERE complaint_id=?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Admin login
    public boolean login(String name, String password) throws SQLException {

        String sql = "SELECT * FROM admin WHERE username=? AND password_hash=SHA2(?,256)";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, password);

            return ps.executeQuery().next();
        }
    }
}