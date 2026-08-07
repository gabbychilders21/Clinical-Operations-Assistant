package main.command;

import main.repository.ClinicalTrialRepository;

public class ViewTrialsCommand implements Command {

    private ClinicalTrialRepository trialRepository;

    public ViewTrialsCommand(ClinicalTrialRepository trialRepository) {
        this.trialRepository = trialRepository;
    }

    @Override
    public boolean execute() {
        trialRepository.loadTrials();
        return true;
    }
}