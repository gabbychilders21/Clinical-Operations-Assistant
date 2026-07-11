package main.model;

public class Patient {

    private String patientID;
    private int age;

    public Patient(String patientID, int age) {
        this.patientID = patientID;
        this.age = age;
    }

    public String getPatientID() {
        return patientID;
    }

    public int getAge() {
        return age;
    }
}