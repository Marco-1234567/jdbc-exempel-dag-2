import java.security.spec.RSAOtherPrimeInfo;
import java.util.Optional;
import java.util.Scanner;

public class PersonController {
    
    PersonService service = new PersonService();
    
    Scanner sc = new Scanner(System.in);
    
    public void runMenu(){

        while(true) {
            System.out.println("=== MENU ===");
            System.out.println("1. lägg till person");
            System.out.println("2. hämta alla personer");
            System.out.println("3. radera en person");
            System.out.println("4. hämta person baserat på id");
            System.out.println("5. uppdatera en person");
            System.out.println("0. avsluta");

            int input = getAnInt();

            switch (input) {
                case 1 -> addPerson();
                case 2 -> getAllPersons();
                case 3 -> deletePerson();
                case 4 -> findById();
                case 5 -> updatePerson();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void updatePerson() {
        System.out.println("ange id");
        int id = getAnInt();
        System.out.println("ange nytt namn:");
        String name = sc.nextLine();
        System.out.println("ange ny ålder:");
        int age = getAnInt();

        Optional<Person> result = service.updatePerson(id,name,age);

        result.ifPresent(p -> System.out.println("uppdaterad: "+ p));
        if(result.isEmpty()){
            System.out.println("id hittades ej");
        }
    }

    private void findById() {
        System.out.println("ange ett id:");
        int id = getAnInt();

        Optional<Person> personOptional = service.getPesonById(id);
        if (personOptional.isPresent()){
            System.out.println("hittade: " + personOptional.get());
        } else {
            System.out.println("ingen person med id " + id + " hittades");
        }
    }

    private void deletePerson() {
        System.out.println("ange id på den du vill radera:");
        int id = getAnInt();

        if (service.deletePerson(id) > 0){
            System.out.println("personen är borta för evigt...");
        } else System.out.println("personen med id "+id+" kunde ej hittas");

    }

    private void addPerson(){
        System.out.println("ange ett namn:");
        String name = sc.nextLine();
        System.out.println("ange en ålder");
        int age = getAnInt();

        service.addPerson(name,age);
    }

    private void getAllPersons(){
        for (Person p: service.getAllPersons()){
            System.out.println(p);
        }
    }

    private int getAnInt() {
        while(!sc.hasNextInt()){
            System.out.println("ange ett heltal");
            sc.nextLine();
        }
        int input = sc.nextInt();
        sc.nextLine();
        return input;
    }



}
