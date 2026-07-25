package main.service;

import main.model.Patient;
import main.model.ClinicalTrial;

public interface MatchingStrategy {

    boolean matches(Patient patient, ClinicalTrial trial);
}