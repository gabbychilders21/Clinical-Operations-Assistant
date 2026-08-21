package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import main.model.Patient;
import main.model.ClinicalTrial;
import main.observer.ConsoleMatchObserver;
import main.observer.MatchObserver;
import main.service.BasicMatchingStrategy;
import main.service.MatchingService;

public class ObserverTest {

    private static class TestObserver implements MatchObserver {

        private boolean notified = false;

        @Override
        public void update(Patient patient, ClinicalTrial trial) {
            notified = true;
        }

        public boolean wasNotified() {
            return notified;
        }
    }

    @Test
    public void testObserverNotifiedWhenPatientMatchesTrial() {

        Patient patient = new Patient("P001", 25);

        ClinicalTrial trial = new ClinicalTrial.Builder()
                .setTrialID("T001")
                .setCancerType("Breast Cancer")
                .setStage("Stage II")
                .setMinimumAge(18)
                .build();

        MatchingService service =
                new MatchingService(new BasicMatchingStrategy());

        TestObserver observer = new TestObserver();

        service.addObserver(observer);

        service.matchPatient(patient, trial);

        assertTrue(observer.wasNotified());
    }

    @Test
    public void testObserverNotNotifiedWhenPatientDoesNotMatchTrial() {

        Patient patient = new Patient("P002", 16);

        ClinicalTrial trial = new ClinicalTrial.Builder()
                .setTrialID("T002")
                .setCancerType("Lung Cancer")
                .setStage("Stage IV")
                .setMinimumAge(18)
                .build();

        MatchingService service =
                new MatchingService(new BasicMatchingStrategy());

        TestObserver observer = new TestObserver();

        service.addObserver(observer);

        service.matchPatient(patient, trial);

        assertFalse(observer.wasNotified());
    }

    @Test
    public void testConsoleMatchObserverDisplaysNotification() {

        Patient patient = new Patient("P001", 25);

        ClinicalTrial trial = new ClinicalTrial.Builder()
                .setTrialID("T001")
                .setCancerType("Breast Cancer")
                .setStage("Stage II")
                .setMinimumAge(18)
                .build();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOut =
                System.out;

        System.setOut(new PrintStream(output));

        ConsoleMatchObserver observer =
                new ConsoleMatchObserver();

        observer.update(patient, trial);

        System.setOut(originalOut);

        assertTrue(
                output.toString()
                        .contains(
                                "Patient P001 matched with trial T001"));
    }
}