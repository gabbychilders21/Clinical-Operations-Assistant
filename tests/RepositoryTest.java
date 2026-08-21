package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import main.repository.ClinicalTrialRepository;
import main.repository.PatientRepository;

public class RepositoryTest {

    @Test
    public void testPatientRepositoryLoadsPatients() {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOut =
                System.out;

        System.setOut(
                new PrintStream(output));

        PatientRepository repository =
                new PatientRepository();

        repository.loadPatients();

        System.setOut(originalOut);

        assertTrue(
                output.toString()
                        .contains("Loading sample patients"));
    }

    @Test
    public void testClinicalTrialRepositoryLoadsTrials() {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOut =
                System.out;

        System.setOut(
                new PrintStream(output));

        ClinicalTrialRepository repository =
                new ClinicalTrialRepository();

        repository.loadTrials();

        System.setOut(originalOut);

        assertTrue(
                output.toString()
                        .contains("Clinical Trials"));

        assertTrue(
                output.toString()
                        .contains("T001"));

        assertTrue(
                output.toString()
                        .contains("T002"));
    }
}