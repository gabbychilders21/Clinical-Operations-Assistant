package main.observer;

import main.model.Patient;
import main.model.ClinicalTrial;

public interface MatchObserver {

    void update(Patient patient, ClinicalTrial trial);
}