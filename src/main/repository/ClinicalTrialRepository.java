package main.repository;

import main.factory.BreastCancerTrialFactory;
import main.factory.ClinicalTrialFactory;
import main.factory.LungCancerTrialFactory;
import main.model.ClinicalTrial;

public class ClinicalTrialRepository {

    public void loadTrials() {

        ClinicalTrialFactory breastCancerFactory =
                new BreastCancerTrialFactory();

        ClinicalTrialFactory lungCancerFactory =
                new LungCancerTrialFactory();

        ClinicalTrial trial1 = breastCancerFactory.createTrial();
        ClinicalTrial trial2 = lungCancerFactory.createTrial();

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