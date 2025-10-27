import java.sql.SQLException;

public class Main {

    //Java DataBase Connectivity
    public static void main(String[] args) {




        try {
            PersonDAO personDAO = new PersonDAO();
            personDAO.getAllPersons();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}