package main;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import main.command.Command;
import main.command.ExitCommand;
import main.command.MatchPatientCommand;
import main.command.ViewPatientsCommand;
import main.command.ViewTrialsCommand;
import main.factory.BreastCancerTrialFactory;
import main.observer.ConsoleMatchObserver;
import main.proxy.PatientDataAccess;
import main.proxy.PatientDataProxy;
import main.proxy.RealPatientDataAccess;
import main.repository.ClinicalTrialRepository;
import main.repository.PatientRepository;
import main.service.BasicMatchingStrategy;
import main.service.MatchingService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PatientRepository patientRepository =
                new PatientRepository();

        ClinicalTrialRepository trialRepository =
                new ClinicalTrialRepository();

        PatientDataAccess realPatientDataAccess =
                new RealPatientDataAccess(
                        patientRepository);

        PatientDataAccess patientDataProxy =
                new PatientDataProxy(
                        realPatientDataAccess,
                        true);

        MatchingService matchingService =
                new MatchingService(
                        new BasicMatchingStrategy());

        matchingService.addObserver(
                new ConsoleMatchObserver());

        Map<String, Command> commands =
                new HashMap<>();

        commands.put(
                "1",
                new ViewPatientsCommand(
                        patientDataProxy));

        commands.put(
                "2",
                new ViewTrialsCommand(
                        trialRepository));

        commands.put(
                "3",
                new MatchPatientCommand(
                        matchingService,
                        new BreastCancerTrialFactory()));

        commands.put(
                "4",
                new ExitCommand());

        boolean running = true;

        System.out.println();
        System.out.println(
                "==================================");
        System.out.println(
                "   Clinical Operations Assistant");
        System.out.println(
                "==================================");
        System.out.println();

        while (running) {

            displayMenu();

            System.out.print(
                    "Select an option: ");

            String choice =
                    scanner.nextLine();

            System.out.println();

            Command command =
                    commands.get(choice);

            if (command != null) {

                running =
                        command.execute();

            } else {

                System.out.println(
                        "Invalid selection.");
            }

            if (running) {

                System.out.println();
                System.out.println(
                        "----------------------------------");
                System.out.println();
            }
        }

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println(
                "1. View Patients");

        System.out.println(
                "2. View Clinical Trials");

        System.out.println(
                "3. Match Patient to Trial");

        System.out.println(
                "4. Exit");

        System.out.println();
    }
}