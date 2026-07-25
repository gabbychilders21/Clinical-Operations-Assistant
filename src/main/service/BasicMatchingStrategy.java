package main.service;

import main.model.Patient;
import main.model.ClinicalTrial;

public class BasicMatchingStrategy implements MatchingStrategy {

    @Override
    public boolean matches(Patient patient, ClinicalTrial trial) {

        return patient.getAge() >= trial.getMinimumAge();
    }
}