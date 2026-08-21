package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import main.Main;

public class %MainTest {

    @Test
    public void testMainMenuFlow() {

        String simulatedInput =
                "1\n" +
                "2\n" +
                "3\n" +
                "9\n" +
                "4\n";

        InputStream originalIn =
                System.in;

        PrintStream originalOut =
                System.out;

        ByteArrayInputStream input =
                new ByteArrayInputStream(
                        simulatedInput.getBytes());

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        try {

            System.setIn(input);

            System.setOut(
                    new PrintStream(output));

            Main.main(new String[]{});

        } finally {

            System.setIn(originalIn);

            System.setOut(originalOut);
        }

        String consoleOutput =
                output.toString();

        assertTrue(
                consoleOutput.contains(
                        "Clinical Operations Assistant"));

        assertTrue(
                consoleOutput.contains(
                        "Access granted: displaying patient data."));

        assertTrue(
                consoleOutput.contains(
                        "Clinical Trials:"));

        assertTrue(
                consoleOutput.contains(
                        "Match notification: Patient P001 matched with trial T001"));

        assertTrue(
                consoleOutput.contains(
                        "Invalid selection."));
    }
}