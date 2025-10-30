package dao;

import model.Person;
import util.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

//        String sql = """
//                CREATE TABLE IF NOT EXISTS accounts(
//                account_id INT PRIMARY KEY AUTO_INCREMENT,
//                person_id INT,
//                balance INT,
//                FOREIGN KEY (person_id) REFERENCES persons(person_id))
//                """;

    public PersonDAO() {

        String sql = """
                CREATE TABLE IF NOT EXISTS persons(
                person_id INT PRIMARY KEY AUTO_INCREMENT,
                person_name VARCHAR(50),
                person_age INT)
                """;

        try(Connection conn = Database.getConnection();
            Statement statement = conn.createStatement()){
            statement.execute(sql);
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sqlQuery = "SELECT * FROM persons";

        try( Connection conn = Database.getConnection();
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sqlQuery);){

            while(rs.next()){
               persons.add(new Person(rs.getInt("person_id"),
                       rs.getString("person_name"),
                       rs.getInt("person_age")));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return persons;

    }

    //name =a',1); DROP TABLE persons; --
//    "INSERT INTO persons (person_name,person_age) VALUES ('a',1);" +
//            " DROP TABLE;" +
//            " --, 45)"

    public void addPerson(Person person){
        String sql = "INSERT INTO persons (person_name,person_age) " +
                "VALUES (?, ?)";

        try(Connection conn = Database.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql)){

            statement.setString(1, person.getName());
            statement.setInt(2,person.getAge());

           statement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }

    }

    public int deletePerson(int id){
        String sql = "DELETE FROM persons WHERE person_id = ?";

        try(Connection conn = Database.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql)){
            statement.setInt(1,id);
            return statement.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }

        return 0;
    }

    public Person getPersonById(int id){
        String sql = "SELECT * FROM persons WHERE person_id = ?";

        try(Connection conn = Database.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql))
           {
               statement.setInt(1,id);
               try(ResultSet rs = statement.executeQuery()){
                   if(rs.next()){
                       return new Person(rs.getInt("person_id"),
                               rs.getString("person_name"),
                               rs.getInt("person_age"));
                   }

               }catch (SQLException e2){
                   e2.printStackTrace();
               }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return  null;
    }

    public int updatePerson(Person person){
        String sql = "UPDATE persons SET person_name = ?, person_age = ? WHERE person_id = ?";
        try(Connection conn = Database.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql)){

            statement.setString(1, person.getName());
            statement.setInt(2,person.getAge());
            statement.setInt(3,person.getId());

           return statement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }
}
