package main.command;

import main.factory.ClinicalTrialFactory;
import main.model.ClinicalTrial;
import main.model.Patient;
import main.service.MatchingService;

public class MatchPatientCommand implements Command {

    private MatchingService matchingService;
    private ClinicalTrialFactory trialFactory;

    public MatchPatientCommand(
            MatchingService matchingService,
            ClinicalTrialFactory trialFactory) {

        this.matchingService = matchingService;
        this.trialFactory = trialFactory;
    }

    @Override
    public boolean execute() {

        Patient patient = new Patient("P001", 25);

        ClinicalTrial trial = trialFactory.createTrial();

        boolean isMatch =
                matchingService.matchPatient(patient, trial);

        if (isMatch) {
            System.out.println(
                    "Patient " + patient.getPatientID()
                    + " matches trial "
                    + trial.getTrialID() + ".");
        } else {
            System.out.println(
                    "Patient " + patient.getPatientID()
                    + " does not match trial "
                    + trial.getTrialID() + ".");
        }

        return true;
    }
}