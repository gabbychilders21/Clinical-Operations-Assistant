package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import main.model.Patient;
import main.model.ClinicalTrial;
import main.service.BasicMatchingStrategy;
import main.service.MatchingService;

public class MatchingServiceTest {

    @Test
    public void testPatientMatchesTrial() {

        Patient patient = new Patient("P001", 25);

        ClinicalTrial trial = new ClinicalTrial.Builder()
                .setTrialID("T001")
                .setCancerType("Breast Cancer")
                .setStage("Stage II")
                .setMinimumAge(18)
                .build();

        MatchingService service =
                new MatchingService(new BasicMatchingStrategy());

        assertTrue(service.matchPatient(patient, trial));
    }

    @Test
    public void testPatientDoesNotMatchTrial() {

        Patient patient = new Patient("P002", 16);

        ClinicalTrial trial = new ClinicalTrial.Builder()
                .setTrialID("T002")
                .setCancerType("Lung Cancer")
                .setStage("Stage IV")
                .setMinimumAge(18)
                .build();

        MatchingService service =
                new MatchingService(new BasicMatchingStrategy());

        assertFalse(service.matchPatient(patient, trial));
    }
}