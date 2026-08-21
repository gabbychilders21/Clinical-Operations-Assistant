package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import main.command.Command;
import main.command.ExitCommand;
import main.command.MatchPatientCommand;
import main.command.ViewPatientsCommand;
import main.command.ViewTrialsCommand;
import main.factory.BreastCancerTrialFactory;
import main.proxy.PatientDataAccess;
import main.proxy.PatientDataProxy;
import main.proxy.RealPatientDataAccess;
import main.repository.ClinicalTrialRepository;
import main.repository.PatientRepository;
import main.service.BasicMatchingStrategy;
import main.service.MatchingService;

public class CommandTest {

    @Test
    public void testMatchPatientCommandContinuesProgram() {

        MatchingService service =
                new MatchingService(
                        new BasicMatchingStrategy());

        Command command =
                new MatchPatientCommand(
                        service,
                        new BreastCancerTrialFactory());

        assertTrue(command.execute());
    }

    @Test
    public void testExitCommandStopsProgram() {

        Command command =
                new ExitCommand();

        assertFalse(command.execute());
    }

    @Test
    public void testViewPatientsCommandContinuesProgram() {

        PatientRepository repository =
                new PatientRepository();

        PatientDataAccess realAccess =
                new RealPatientDataAccess(repository);

        PatientDataAccess proxy =
                new PatientDataProxy(
                        realAccess,
                        true);

        Command command =
                new ViewPatientsCommand(proxy);

        assertTrue(command.execute());
    }

    @Test
    public void testViewTrialsCommandContinuesProgram() {

        ClinicalTrialRepository repository =
                new ClinicalTrialRepository();

        Command command =
                new ViewTrialsCommand(repository);

        assertTrue(command.execute());
    }
}