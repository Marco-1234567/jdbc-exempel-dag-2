import java.sql.SQLException;

public class Main {

    //Java DataBase Connectivity
    public static void main(String[] args) {

        PersonDAO personDAO = new PersonDAO();


        try {
            personDAO.getAllPersons();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}