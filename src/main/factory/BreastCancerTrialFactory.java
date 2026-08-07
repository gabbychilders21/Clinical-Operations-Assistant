package main.factory;

import main.model.ClinicalTrial;

public class BreastCancerTrialFactory extends ClinicalTrialFactory {

    @Override
    public ClinicalTrial createTrial() {

        return new ClinicalTrial.Builder()
                .setTrialID("T001")
                .setCancerType("Breast Cancer")
                .setStage("Stage II")
                .setMinimumAge(18)
                .build();
    }
}