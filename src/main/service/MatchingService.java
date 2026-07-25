package main.service;

import main.model.Patient;
import main.model.ClinicalTrial;

public class MatchingService {

    private MatchingStrategy matchingStrategy;

    public MatchingService(MatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
    }

    public boolean matchPatient(Patient patient, ClinicalTrial trial) {
        return matchingStrategy.matches(patient, trial);
    }
}