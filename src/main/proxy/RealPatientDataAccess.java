package main.proxy;

import main.repository.PatientRepository;

public class RealPatientDataAccess implements PatientDataAccess {

    private PatientRepository patientRepository;

    public RealPatientDataAccess(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void viewPatients() {
        patientRepository.loadPatients();
    }
}