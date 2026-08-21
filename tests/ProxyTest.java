package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import main.proxy.PatientDataAccess;
import main.proxy.PatientDataProxy;
import main.proxy.RealPatientDataAccess;
import main.repository.PatientRepository;

public class ProxyTest {

    private static class TestPatientDataAccess
            implements PatientDataAccess {

        private boolean accessed = false;

        @Override
        public void viewPatients() {
            accessed = true;
        }

        public boolean wasAccessed() {
            return accessed;
        }
    }

    @Test
    public void testAuthorizedAccess() {

        TestPatientDataAccess realAccess =
                new TestPatientDataAccess();

        PatientDataProxy proxy =
                new PatientDataProxy(
                        realAccess,
                        true);

        proxy.viewPatients();

        assertTrue(realAccess.wasAccessed());
    }

    @Test
    public void testUnauthorizedAccess() {

        TestPatientDataAccess realAccess =
                new TestPatientDataAccess();

        PatientDataProxy proxy =
                new PatientDataProxy(
                        realAccess,
                        false);

        proxy.viewPatients();

        assertFalse(realAccess.wasAccessed());
    }

    @Test
    public void testRealPatientDataAccessLoadsPatients() {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOut =
                System.out;

        System.setOut(new PrintStream(output));

        PatientRepository repository =
                new PatientRepository();

        RealPatientDataAccess realAccess =
                new RealPatientDataAccess(repository);

        realAccess.viewPatients();

        System.setOut(originalOut);

        assertTrue(
                output.toString()
                        .contains(
                                "Loading sample patients"));
    }
}