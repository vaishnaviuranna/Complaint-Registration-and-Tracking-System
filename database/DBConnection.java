package database;

import java.sql.*;

public class DBConnection {

    // Connect Java to MySQL
    public static Connection connect() throws SQLException {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/complaint_db",
            "root",
            ""
        );

        return con;
    }
}