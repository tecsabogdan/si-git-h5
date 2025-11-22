package ro.scoalainformala.tema;

import java.util.*;

public class PersonManager {
    private Set<Person> personByName;
    private Set<Person> personByAge;
    private Map<Person, List<Hobby>> hobbiesByPerson;

    public PersonManager() {
        this.personByName = new TreeSet<>(new PersonComparatorByName());
        this.personByAge = new TreeSet<>(new PersonComparatorByAge());
        this.hobbiesByPerson = new HashMap<>();
    }

    public void addPerson(Person p) {
        personByName.add(p);
        personByAge.add(p);
    }

    public void printPersonByName() {
        for (Person p : personByName) {
            System.out.println(p.getFirstName() + " " + p.getLastName() +
                    " - varsta: " + p.getAge());
        }
    }

    public void printPersonByAge() {
        for (Person p : personByAge) {
            System.out.println(p.getFirstName() + " " + p.getLastName() +
                    " - varsta: " + p.getAge());
        }
    }

    public void addHobbiesForPerson(Person person, List<Hobby> hobbies) {
        hobbiesByPerson.put(person, hobbies);
    }

    public void printHobbiesAndCountriesForPerson(Person person) {
        List<Hobby> hobbies = hobbiesByPerson.get(person);
        if (hobbies == null || hobbies.isEmpty()) {
            System.out.println("Nu exista hobby-uri pentru aceasta persoana.");
            return;
        }

        for (Hobby hobby : hobbies) {
            Set<String> countries = new HashSet<>();
            for (Address address : hobby.getAddresses()) {
                countries.add(address.getCountry().getName());
            }

            System.out.println("Hobby: " + hobby.getName() +
                    ", se poate practica in tarile: " + countries);
        }
    }
}
