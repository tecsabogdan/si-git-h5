package ro.scoalainformala.tema;

import java.util.List;

public class Hobby {
    private String name;
    private int frequencyPerWeek;
    private List<Address> addresses;

    public Hobby(String name, int frequencyPerWeek, List<Address> addresses) {
        this.name = name;
        this.frequencyPerWeek = frequencyPerWeek;
        this.addresses = addresses;
    }

    public String getName() { return name; }

    public int getFrequencyPerWeek() { return frequencyPerWeek; }

    public List<Address> getAddresses() { return addresses; }
}