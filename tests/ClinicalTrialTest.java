package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import main.model.ClinicalTrial;

public class ClinicalTrialTest {

    @Test
    public void testClinicalTrialBuilder() {

        ClinicalTrial trial = new ClinicalTrial.Builder()
                .setTrialID("T001")
                .setCancerType("Breast Cancer")
                .setStage("Stage II")
                .setMinimumAge(18)
                .build();

        assertEquals("T001", trial.getTrialID());
        assertEquals("Breast Cancer", trial.getCancerType());
        assertEquals("Stage II", trial.getStage());
        assertEquals(18, trial.getMinimumAge());
    }
}