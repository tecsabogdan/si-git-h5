package ro.scoalainformala.tema;

public class Hired extends Person{
    private String companyName;

    public Hired(String firstName, String lastName, int age, String companyName) {
        super(firstName, lastName, age);
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }
}