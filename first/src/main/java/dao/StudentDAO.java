package dao;

import java.sql.*;

import model.Student;
import util.DBConnection;

public class StudentDAO {

    public String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }

    public boolean saveStudent(Student s) {
        String sql = "INSERT INTO student(account_number, name, email, password, pin, balance) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getAccountNumber());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPassword());
            ps.setString(5, s.getPin());
            ps.setDouble(6, s.getBalance());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Student getByAccountNumber(String acc) {
        String sql = "SELECT * FROM student WHERE account_number=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, acc);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return extract(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Student login(String acc, String password) {

        Student s = getByAccountNumber(acc);
        if (s == null) return null;

        // 🔴 check lock
        if (s.getLockUntil() != null &&
            s.getLockUntil().after(new Timestamp(System.currentTimeMillis()))) {
            return null;
        }

        if (s.getPassword().equals(password)) {
            resetLogin(s.getId());
            return s;
        } else {
            incrementLogin(s);
            return null;
        }
    }

    private void incrementLogin(Student s) {
        int attempts = s.getLoginAttempts() + 1;

        if (attempts >= 3) {
            lockAccount(s.getId());
        }

        String sql = "UPDATE student SET login_attempts=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, attempts);
            ps.setInt(2, s.getId());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resetLogin(int id) {
        String sql = "UPDATE student SET login_attempts=0, lock_until=NULL WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void lockAccount(int id) {
        String sql = "UPDATE student SET lock_until=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            long time = System.currentTimeMillis() + (5 * 60 * 1000); // 5 min
            ps.setTimestamp(1, new Timestamp(time));
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean verifyPin(Student s, String pin) {

        if (s.getLockUntil() != null &&
            s.getLockUntil().after(new Timestamp(System.currentTimeMillis()))) {
            return false;
        }

        if (s.getPin().equals(pin)) {
            resetPin(s.getId());
            return true;
        } else {
            incrementPin(s);
            return false;
        }
    }

    private void incrementPin(Student s) {
        int attempts = s.getPinAttempts() + 1;

        if (attempts >= 3) {
            lockAccount(s.getId());
        }

        String sql = "UPDATE student SET pin_attempts=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, attempts);
            ps.setInt(2, s.getId());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resetPin(int id) {
        String sql = "UPDATE student SET pin_attempts=0 WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean updateBalance(int id, double balance) {
        String sql = "UPDATE student SET balance=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private Student extract(ResultSet rs) throws SQLException {
        Student s = new Student();

        s.setId(rs.getInt("id"));
        s.setAccountNumber(rs.getString("account_number"));
        s.setName(rs.getString("name"));
        s.setEmail(rs.getString("email"));
        s.setPassword(rs.getString("password"));
        s.setPin(rs.getString("pin"));
        s.setBalance(rs.getDouble("balance"));
        s.setLoginAttempts(rs.getInt("login_attempts"));
        s.setPinAttempts(rs.getInt("pin_attempts"));
        s.setLockUntil(rs.getTimestamp("lock_until"));

        return s;
    }
}