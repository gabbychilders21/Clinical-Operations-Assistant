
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
