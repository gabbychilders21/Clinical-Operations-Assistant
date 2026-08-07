# SE450-Project
## Sprint 1 Checklist
-Are you in a Group?
    -No
– If so, who else is in your group?
    -n/a
– Do you have your GitHub account set up?
    -yes
– Do you have a public repository for your Project?
    -yes
– What is the link to your GitHub repository?
    - https://github.com/gabbychilders21/SE450-Project.git
– If you are in a group, does everyone have write access to the github repo?
    -n/a
– Do you have a “Hello World” program that compiles and runs?
    -yes
– Where is the entry point to your project? (src/main/Main.java for
example)
    -src/main/HelloWorld.java

## Sprint 2
Project Idea: Clinical Operation Assistant

Project Overview:
The Clinical Operations Assistant will be designed to support basic clinical trial operations. The application will allow users to view patient records, review available clinical trials, evaluate patient eligibilty, identify potential trial matches, and geeerate matching results.

The finished application will allow a user to:
    - View available patients
    - View available clinical trials
    - Search for a patient or clinical trial
    - Compare patient information with trial eligibility
    - Display reasons a patient does or does not meet selected criteria
    - Generate a clinical trial matching report
    - Interact with the applocation through a command line menu


## Sprint 3

### Design Patterns

1. Builder Pattern
   - ClinicalTrial
   - ClinicalTrial.Builder

2. Strategy Pattern
   - MatchingStrategy
   - BasicMatchingStrategy
   - MatchingService

### Final Submission Plan

For the final submission, I plan to demonstrate a working Clinical Operations Assistant through the command line menu. The application will allow users to view patients and clinical trials and demonstrate patient-to-trial matching.

### Implementation Problems

I experienced some Java version configuration issues and had to configure JUnit 5 for testing. These issues were solved and didn't prevent the completion of the Sprint 3 requirements.


## Sprint 4

### Design Patterns

1. Command
    -  Command
    -  ViewPatientsCommand
    -  ViewTrialsCommand
    -  MatchPatientCommand
    -  ExitCommand 

2. Factory Method Pattern

    -  ClinicalTrialFactory
    -  BreastCancerTrialFactory
    -  LungCancerTrialFactory
    -  ClinicalTrial


### Final Submission Plan

For the final submission, I plan to demonstrate a working Clinical Operations Assistant using the command-line menu. The application will allow a user to view sample patients, view available clinical trials, and match a patient to a clinical trial.

The demonstration will also show how the design patterns work together within the application. The Builder Pattern constructs clinical trial objects, the Strategy Pattern handles patient-to-trial matching, the Command Pattern handles menu actions, and the Factory Method Pattern creates different types of clinical trials.

### Implementation Problems

No major implementation problems prevented the completion of Sprint 4. The existing menu logic was refactored to use Command objects, and clinical trial creation was refactored to use the Factory Method Pattern while continuing to use the Builder Pattern.

