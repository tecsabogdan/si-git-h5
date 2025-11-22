package ro.scoalainformala.tema;

import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        Person person1 = new Student("Andrei", "Marinescu", 23, "Universitatea Bucuresti");
        Person person2 = new Hired("Mihai", "Bendeac", 31, "Doctor");
        Person person3 = new Unemployed("Radu", "Tudor", 29);

        PersonManager personManager = new PersonManager();

        personManager.addPerson(person1);
        personManager.addPerson(person2);
        personManager.addPerson(person3);

        System.out.println("Persoane ordonate dupa nume:");
        personManager.printPersonByName();
        System.out.println("=============================");

        System.out.println("Persoane ordonate dupa varsta:");
        personManager.printPersonByAge();
        System.out.println("=============================");

        Country ro = new Country("Romania", "RO");
        Country uk = new Country("United Kingdom", "UK");
        Country bz = new Country("Brazil", "BZ");

        Address clujPark = new Address("Aleea Stadionului 10", "Cluj", ro);
        Address sovataPool = new Address("Str. Macesilor 5", "Sovata", ro);
        Address liverpoolStadium = new Address("Anfield Road 1", "Liverpool", uk);
        Address rioBeach = new Address("Coppa Street 20", "Rio de Janeiro", bz);

        Hobby running = new Hobby("Cycling", 3, Arrays.asList(clujPark, liverpoolStadium));
        Hobby swimming = new Hobby("Swimming", 2, Arrays.asList(sovataPool, rioBeach));
        Hobby reading = new Hobby("Reading", 5, Collections.singletonList(clujPark));

        personManager.addHobbiesForPerson(person1, Arrays.asList(running, reading));
        personManager.addHobbiesForPerson(person2, Arrays.asList(swimming));
        personManager.addHobbiesForPerson(person3, Arrays.asList(running, swimming));

        System.out.println("Hobby-uri pentru " + person3.getFirstName() + " " + person3.getLastName());
        personManager.printHobbiesAndCountriesForPerson(person3);
        System.out.println("=============================");

        System.out.println("Hobby-uri pentru " + person2.getFirstName() + " " + person2.getLastName());
        personManager.printHobbiesAndCountriesForPerson(person2);
        System.out.println("=============================");

        System.out.println("Hobby-uri pentru " + person1.getFirstName() + " " + person1.getLastName());
        personManager.printHobbiesAndCountriesForPerson(person1);
        System.out.println("=============================");
    }
}