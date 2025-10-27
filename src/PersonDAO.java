import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PersonDAO {

    public void getAllPersons() throws SQLException {
        String sqlQuery = "SELECT * FROM persons";

        try( Connection conn = Database.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sqlQuery);){

            while(rs.next()){
                System.out.print("name: " + rs.getString("person_name"));
                System.out.println(", age: " + rs.getInt("person_age")+ " years old");
            }
        }



    }
}
