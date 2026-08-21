package main.observer;

import main.model.Patient;
import main.model.ClinicalTrial;

public class ConsoleMatchObserver implements MatchObserver {

    @Override
    public void update(Patient patient, ClinicalTrial trial) {
        System.out.println(
                "Match notification: Patient "
                + patient.getPatientID()
                + " matched with trial "
                + trial.getTrialID()
        );
    }
}