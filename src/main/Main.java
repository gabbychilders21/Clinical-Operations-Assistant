package main;

import java.util.Scanner;

import main.repository.PatientRepository;
import main.repository.ClinicalTrialRepository;
import main.service.BasicMatchingStrategy;
import main.service.MatchingService;
import main.model.Patient;
import main.model.ClinicalTrial;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PatientRepository patientRepository =
                new PatientRepository();

        ClinicalTrialRepository trialRepository =
                new ClinicalTrialRepository();

        MatchingService matchingService =
                new MatchingService(new BasicMatchingStrategy());
       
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
                    Patient patient = new Patient("P001", 25);

                    ClinicalTrial trial = new ClinicalTrial.Builder()
                        .setTrialID("T001")
                        .setCancerType("Breast Cancer")
                        .setStage("Stage II")
                        .setMinimumAge(18)
                        .build();

                    boolean isMatch =
                        matchingService.matchPatient(patient, trial);

                    if (isMatch) {
                        System.out.println(
                            "Patient " + patient.getPatientID()
                            + " matches trial " + trial.getTrialID() + ".");
                    } else {
                        System.out.println(
                            "Patient " + patient.getPatientID()
                            + " does not match trial "
                            + trial.getTrialID() + ".");
                    }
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