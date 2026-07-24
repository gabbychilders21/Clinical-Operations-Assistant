package main.repository;

import main.model.ClinicalTrial;

public class ClinicalTrialRepository {

    public void loadTrials() {

        ClinicalTrial trial1 = new ClinicalTrial.Builder()
                .setTrialID("T001")
                .setCancerType("Breast Cancer")
                .setStage("Stage II")
                .setMinimumAge(18)
                .build();

        ClinicalTrial trial2 = new ClinicalTrial.Builder()
                .setTrialID("T002")
                .setCancerType("Lung Cancer")
                .setStage("Stage IV")
                .setMinimumAge(21)
                .build();

        System.out.println("Clinical Trials:");
        System.out.println(
                trial1.getTrialID() + " - "
                + trial1.getCancerType() + " - "
                + trial1.getStage());

        System.out.println(
                trial2.getTrialID() + " - "
                + trial2.getCancerType() + " - "
                + trial2.getStage());
    }
}