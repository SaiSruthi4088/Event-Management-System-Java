package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.DBConnection;
import model.Event;

public class EventDAO {

    public boolean addEvent(Event event) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();

            String sql = "INSERT INTO events (name, location, date, time, description) VALUES (?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);

            ps.setString(1, event.getName());
            ps.setString(2, event.getLocation());
            ps.setDate(3, event.getDate());       // ✅ already Date
            ps.setTime(4, event.getTime());       // ✅ already Time
            ps.setString(5, event.getDescription());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

