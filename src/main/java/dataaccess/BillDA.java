package dataaccess;

import connection.ConnectionFactory;
import model.Bill;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * dataaccess obj for log table
 * adds and reads bills, no edit/delete
 */

public class BillDA {

    /**
     * adds a bill in the log table
     * @param bill
     */
    public void insert(Bill bill) {
        String text = "Client " + bill.clientName() + " ordered " +
                bill.quantity() + " x " + bill.productName() +
                ". Total: " + bill.total();

        String query = "INSERT INTO Log (billText) VALUES (?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, text);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * returns all bills from log table
     * @return
     */
    public List<String> findAll() {
        List<String> logs = new ArrayList<>();
        String query = "SELECT billText FROM Log";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                logs.add(rs.getString("billText"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return logs;
    }
}
