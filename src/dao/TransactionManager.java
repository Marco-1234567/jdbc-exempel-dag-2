package dao;

import util.Database;

import java.sql.Connection;
import java.sql.SQLException;

public class TransactionManager {

    private static final ThreadLocal<Connection> connectionHolder = new ThreadLocal<>();

    public static void begin() {
        try{Connection conn = Database.getConnection();
            conn.setAutoCommit(false);
            connectionHolder.set(conn);

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void commit(){
        try(Connection conn = connectionHolder.get()) {
            if(conn != null){
                conn.commit();
                conn.close();
                connectionHolder.remove();
            }
        } catch ( SQLException e){
            e.printStackTrace();
        }
    }

    public static void rollback(){
        try(Connection conn = connectionHolder.get()){
            if(conn != null){
                conn.rollback();
                conn.close();
                connectionHolder.remove();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection conn = connectionHolder.get();
        if(conn == null){
            conn = Database.getConnection();
        }
        return conn;
    }


}
