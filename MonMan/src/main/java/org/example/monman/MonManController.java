package org.example.monman;



import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MonManController {

    public void addTransactionToDatabase(Long account_id, BigDecimal amount, String category, String description) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3000/monman_db?useSSL=false&serverTimezone=UTC", "root", "V!nsmoke3ji")) {
            // Prepare the SQL statement for adding a transaction
            String sql = "INSERT INTO transactions_table (account_id, amount, category, description, transaction_date) VALUES (?, ?, ?, ?, NOW())";

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // Set the parameters for the prepared statement
                pstmt.setLong(1, account_id);
                pstmt.setBigDecimal(2, amount);
                pstmt.setString(3, category);
                pstmt.setString(4, description);

                // Execute the prepared statement to add the transaction
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}


