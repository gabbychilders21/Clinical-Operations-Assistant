package main.service;

import main.model.Patient;
import main.model.ClinicalTrial;
import main.observer.MatchObserver;

import java.util.ArrayList;
import java.util.List;

public class MatchingService {

    private MatchingStrategy matchingStrategy;
    private final List<MatchObserver> observers = new ArrayList<>();

    public MatchingService(MatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
    }

    public void addObserver(MatchObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(MatchObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(Patient patient, ClinicalTrial trial) {
        for (MatchObserver observer : observers) {
            observer.update(patient, trial);
        }
    }

    public boolean matchPatient(Patient patient, ClinicalTrial trial) {
        boolean matches = matchingStrategy.matches(patient, trial);

        if (matches) {
            notifyObservers(patient, trial);
        }

        return matches;
    }
}