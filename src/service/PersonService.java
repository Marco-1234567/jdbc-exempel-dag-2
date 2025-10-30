package service;

import dao.PersonDAO;
import model.Person;

import java.util.List;
import java.util.Optional;

public class PersonService {

    PersonDAO dao = new PersonDAO();

    public List<Person> getAllPersons(){
        return dao.getAllPersons();
    }

    public Optional<Person> getPesonById(int id){

        Optional<Person> opt = Optional.ofNullable(dao.getPersonById(id));
        return opt;
    }

    public void addPerson(String name, int age){
        if(age < 0){
            System.out.println("ålder måste vara positivt");
            return;
        }

        dao.addPerson(new Person(name,age));
    }

    public int deletePerson(int id){
        return dao.deletePerson(id);
    }

    public Optional<Person> updatePerson(int id, String name, int age){

//        Optional<model.Person> opt = getPesonById(id);
//        if ((opt.isPresent())){
//            opt.get().setName(name);
//            opt.get().setAge(age);
//            dao.updatePerson(opt.get());
//        }
        Person person = new Person(id,name,age);
        if (dao.updatePerson(person) > 0){
            return Optional.of(person);
        } else return Optional.empty();

    }
}
