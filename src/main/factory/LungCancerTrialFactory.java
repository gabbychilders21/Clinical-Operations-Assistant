package main.factory;

import main.model.ClinicalTrial;

public class LungCancerTrialFactory extends ClinicalTrialFactory {

    @Override
    public ClinicalTrial createTrial() {

        return new ClinicalTrial.Builder()
                .setTrialID("T002")
                .setCancerType("Lung Cancer")
                .setStage("Stage IV")
                .setMinimumAge(21)
                .build();
    }
}