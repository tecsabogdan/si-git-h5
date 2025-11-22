package ro.scoalainformala.tema;

import java.util.Comparator;

public class PersonComparatorByName implements Comparator<Person> {

    @Override
    public int compare(Person person1, Person person2) {
        int lastNameCompare = person1.getLastName().compareToIgnoreCase(person2.getLastName());
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }
        int firstNameCompare = person1.getFirstName().compareToIgnoreCase(person2.getFirstName());
        if (firstNameCompare != 0) {
            return firstNameCompare;
        }
        return Integer.compare(person1.getAge(), person2.getAge());
    }
}