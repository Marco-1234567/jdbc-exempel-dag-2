package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


// controller <-> service <-> dao/repo <-> databas
public class Database {

    private static final String URL_ROOT = "jdbc:mysql://localhost:3306/";

    private static final String USER = "root";

    private static final String PASSWORD = System.getenv("MYSQL_PASSWORD");

    private static final String DB_NAME = "exempel_db";

    private static final String MULTIQUERIES = "?allowMultiQueries=true";


    static {
        String sqlPerons = """
                CREATE TABLE IF NOT EXISTS persons(
                person_id INT PRIMARY KEY AUTO_INCREMENT,
                person_name VARCHAR(50),
                person_age INT)
                """;

        String sqlAccount = """
                CREATE TABLE IF NOT EXISTS accounts(
                account_id INT PRIMARY KEY AUTO_INCREMENT,
                person_id INT,
                balance INT,
                FOREIGN KEY (person_id) REFERENCES persons(person_id))
                """;
        try (
                Connection conn = DriverManager.getConnection(URL_ROOT, USER, PASSWORD);
                Statement statementDB = conn.createStatement()
               ) {
                    statementDB.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
                    System.out.println("databas " + DB_NAME + " redo");




        } catch (SQLException e) {
            System.out.println("kunde inte skapa databas:" + e.getMessage());
        }
        try (
                Connection conn = DriverManager.getConnection(URL_ROOT+DB_NAME, USER, PASSWORD);
                Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(sqlPerons);


        } catch (SQLException e) {
            System.out.println("kunde int skapa tabell persons:" + e.getMessage());
        }
        try (
                Connection conn = DriverManager.getConnection(URL_ROOT+DB_NAME, USER, PASSWORD);
                Statement sttP = conn.createStatement()) {
            sttP.executeUpdate(sqlAccount);


        } catch (SQLException e) {
            System.out.println("kunde inte skapa tabell accounts:" + e.getMessage());
        }


    }

    public static Connection getConnection() throws SQLException {
        String url_db = URL_ROOT + DB_NAME + MULTIQUERIES;
        return DriverManager.getConnection(url_db, USER, PASSWORD);
    }
}
