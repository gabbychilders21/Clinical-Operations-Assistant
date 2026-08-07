package main.command;

import main.repository.PatientRepository;

public class ViewPatientsCommand implements Command {

    private PatientRepository patientRepository;

    public ViewPatientsCommand(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public boolean execute() {
        patientRepository.loadPatients();
        return true;
    }
}