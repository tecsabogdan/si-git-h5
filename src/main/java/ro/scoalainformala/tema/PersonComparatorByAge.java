package ro.scoalainformala.tema;

import java.util.Comparator;

public class PersonComparatorByAge implements Comparator<Person> {
    @Override
    public int compare(Person person1, Person person2) {
        int ageCompare = Integer.compare(person1.getAge(), person2.getAge());
        if (ageCompare != 0) {
            return ageCompare;
        }
        int lastNameCompare = person1.getLastName().compareToIgnoreCase(person2.getLastName());
        if (lastNameCompare != 0) {
            return lastNameCompare;
        }
        return person1.getFirstName().compareToIgnoreCase(person2.getFirstName());
    }
}