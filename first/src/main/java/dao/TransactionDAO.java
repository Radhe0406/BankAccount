package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Transaction;
import util.DBConnection;

public class TransactionDAO {

    // 🔹 INSERT TRANSACTION
    public void addTransaction(Transaction t) {
        String sql = "INSERT INTO transactions(sender_acc, receiver_acc, amount, type) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getSenderAcc());
            ps.setString(2, t.getReceiverAcc());
            ps.setDouble(3, t.getAmount());
            ps.setString(4, t.getType());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 GET ALL TRANSACTIONS FOR USER
    public List<Transaction> getTransactions(String acc) {
        List<Transaction> list = new ArrayList<>();

        String sql = "SELECT * FROM transactions WHERE sender_acc = ? OR receiver_acc = ? ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, acc);
            ps.setString(2, acc);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setSenderAcc(rs.getString("sender_acc"));
                t.setReceiverAcc(rs.getString("receiver_acc"));
                t.setAmount(rs.getDouble("amount"));
                t.setType(rs.getString("type"));
                t.setCreatedAt(rs.getTimestamp("created_at"));

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}