package main;

import java.util.Scanner;

import main.repository.PatientRepository;
import main.repository.ClinicalTrialRepository;
import main.service.MatchingService;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PatientRepository patientRepository =
                new PatientRepository();

        ClinicalTrialRepository trialRepository =
                new ClinicalTrialRepository();

        MatchingService matchingService =
                new MatchingService();

        boolean running = true;

        System.out.println("==================================");
        System.out.println("   Clinical Operations Assistant");
        System.out.println("==================================");

        while (running) {
            displayMenu();

            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    patientRepository.loadPatients();
                    break;
                case "2":
                    trialRepository.loadTrials();
                    break;
                case "3":
                    matchingService.matchPatient();
                    break;
                case "4":
                    running = false;
                    System.out.println(
                            "Exiting Clinical Operations Assistant.");
                    break;
                default:
                    System.out.println("Invalid selection.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("1. View Patients");
        System.out.println("2. View Clinical Trials");
        System.out.println("3. Match Patient to Trial");
        System.out.println("4. Exit");
    }
}