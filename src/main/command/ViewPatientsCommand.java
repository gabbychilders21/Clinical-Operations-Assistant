package main.command;

import main.proxy.PatientDataAccess;

public class ViewPatientsCommand implements Command {

    private PatientDataAccess patientDataAccess;

    public ViewPatientsCommand(
            PatientDataAccess patientDataAccess) {

        this.patientDataAccess = patientDataAccess;
    }

    @Override
    public boolean execute() {

        patientDataAccess.viewPatients();

        return true;
    }
}