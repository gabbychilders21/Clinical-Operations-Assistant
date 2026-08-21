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



### Final Submission

### Final Design Patterns
The completed Clinical Operations Assistant implements six design patterns

1. Builder Pattern
Relevant classes:
- ClinicalTrial
- ClinicalTrial.Builder

The Builder Pattern constructs ClinicalTrial objects by allowing properties such as trial ID, cancer type, stage, and minimum age to be configured before the final object is built.

2. Strategy Pattern
Relevant classes/interfaces:
- MatchingStrategy
- BasicMatchingStrategy
- MatchingService

The Strategy Pattern encapsulates the patient-to-trial matching algorithm. MatchingService delegates the matching decision to a MatchingStrategy, allowing the matching algorithm to be changed or extended independently.

3. Command Pattern
Relevant classes/interfaces:
- Command
- ViewPatientsCommand
- ViewTrialsCommand
- MatchPatientCommand
- ExitCommand
- Main

The Command Pattern encapsulates each command-line menu operation as an object. Main maps user selections to Command objects and executes the selected command.

4. Factory Method Pattern
Relevant classes:
- ClinicalTrialFactory
- BreastCancerTrialFactory
- LungCancerTrialFactory
- ClinicalTrial

The Factory Method Pattern provides an abstraction for clinical trial creation. The concrete breast cancer and lung cancer factories create their respective clinical trials while using the Builder Pattern to construct the resulting objects.

5. Observer Pattern
Relevant classes/interfaces:
- MatchObserver
- ConsoleMatchObserver
- MatchingService

The Observer Pattern provides notifications when a successful patient-to-trial match occurs. MatchingService maintains registered MatchObserver objects and notifies them when its matching strategy identifies a successful match. ConsoleMatchObserver displays the resulting match notification.

6. Proxy Pattern
Relevant classes/interfaces:
- PatientDataAccess
- PatientDataProxy
- RealPatientDataAccess
- PatientRepository

The Proxy Pattern is implemented as a protection proxy for patient information. PatientDataProxy checks whether access is authorized before delegating the request to RealPatientDataAccess, which retrieves the patient information through PatientRepository.

### Final Application Functionality
The completed application provides a command-line menu with the following options:

View Patients
View Clinical Trials
Match Patient to Trial
Exit

The design patterns work together within these operations. Commands control menu actions, the Proxy controls access to patient information, factories and Builder create clinical trial objects, Strategy determines patient eligibility, and Observer provides notifications when a successful match occurs.


### Testing
JUnit 5 is used to test the application.
Tests cover:
- Clinical trial construction
- Clinical trial factories
- Command execution
- Patient-to-trial matching
- Observer notifications
- Proxy authorization behavior
- Patient and clinical trial repositories
- Main application flow

All final JUnit tests pass.

Final IntelliJ code coverage:
- Class coverage: 100%
- Method coverage: 92%
- Line coverage: 98%
- Branch coverage: 100%

### UML Diagrams
A separate UML diagram is included for each implemented design pattern:
- Builder Pattern
- Strategy Pattern
- Command Pattern
- Factory Method Pattern
- Observer Pattern
- Proxy Pattern

The UML diagrams are located in the root directory of the project repository.

### Incomplete Functionality
The application uses a small set of sample patient and clinical trial data rather than a persistent database or external clinical trial data source.

The application does not provide a graphical user interface. User interaction is performed through the command-line menu.

These limitations do not prevent the application from demonstrating its intended clinical operations workflow and six implemented design patterns.

### Known Bugs
There are no known unresolved bugs in the final submission!