package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import main.factory.BreastCancerTrialFactory;
import main.factory.ClinicalTrialFactory;
import main.factory.LungCancerTrialFactory;
import main.model.ClinicalTrial;

public class ClinicalTrialFactoryTest {

    @Test
    public void testBreastCancerTrialFactory() {

        ClinicalTrialFactory factory =
                new BreastCancerTrialFactory();

        ClinicalTrial trial =
                factory.createTrial();

        assertEquals(
                "T001",
                trial.getTrialID());

        assertEquals(
                "Breast Cancer",
                trial.getCancerType());

        assertEquals(
                "Stage II",
                trial.getStage());

        assertEquals(
                18,
                trial.getMinimumAge());
    }

    @Test
    public void testLungCancerTrialFactory() {

        ClinicalTrialFactory factory =
                new LungCancerTrialFactory();

        ClinicalTrial trial =
                factory.createTrial();

        assertEquals(
                "T002",
                trial.getTrialID());

        assertEquals(
                "Lung Cancer",
                trial.getCancerType());

        assertEquals(
                "Stage IV",
                trial.getStage());

        assertEquals(
                21,
                trial.getMinimumAge());
    }
}