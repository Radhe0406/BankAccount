package Test;
import java.sql.Connection;
import util.DBConnection;

public class TestDB {

    public static void main(String[] args) {

        Connection con = null;

        try {
            con = DBConnection.getConnection();

            if (con != null && !con.isClosed()) {
                System.out.println("✅ Database connection successful!");
            } else {
                System.out.println("❌ Connection failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } 
        
        finally {
            try {
                if (con != null && !con.isClosed()) {
                    con.close();
                    System.out.println("🔌 Connection closed.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}