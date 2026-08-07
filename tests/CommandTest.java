package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import main.command.Command;
import main.command.ExitCommand;
import main.command.MatchPatientCommand;
import main.factory.BreastCancerTrialFactory;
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
}