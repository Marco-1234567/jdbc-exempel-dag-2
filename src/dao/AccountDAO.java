package dao;

import model.Account;
import util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    public void createAccount(Account account) {
        String sql = "INSERT INTO accounts (person_id, balance) VALUES (?,?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setInt(1, account.getPersonId());
            statement.setInt(2, account.getBalance());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public int getBalanceById(int id) {
        String sql = "SELECT balance FROM accounts WHERE person_id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("balance");

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return  0;
    }

    public void adjustBalance(int personId, int amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE person_id = ?";

        try{
            PreparedStatement ps = TransactionManager.getConnection().prepareStatement(sql);
            ps.setInt(1,amount);
            ps.setInt(2,personId);
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
