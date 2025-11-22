package ro.scoalainformala.tema;

public class Student extends Person{
    private String studentId;

    public Student(String firstName, String lastName, int age, String studentId) {
        super(firstName, lastName, age);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }
}