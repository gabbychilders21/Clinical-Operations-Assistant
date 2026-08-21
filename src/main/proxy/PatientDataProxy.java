package main.proxy;

public class PatientDataProxy implements PatientDataAccess {

    private PatientDataAccess realPatientDataAccess;
    private boolean authorized;

    public PatientDataProxy(
            PatientDataAccess realPatientDataAccess,
            boolean authorized) {

        this.realPatientDataAccess = realPatientDataAccess;
        this.authorized = authorized;
    }

    @Override
    public void viewPatients() {

        if (authorized) {

            System.out.println(
                    "Access granted: displaying patient data.");

            realPatientDataAccess.viewPatients();

        } else {

            System.out.println(
                    "Access denied: unauthorized patient data access.");
        }
    }
}