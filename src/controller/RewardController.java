package src.controller;

import java.util.*;

import src.model.RewardTier;
import src.util.CSVHandler;

public class RewardController {
    private List<RewardTier> rewards;
    private final String FILE_PATH = "data/rewards.csv";

    public RewardController() {
        loadRewards();
    }

    private void loadRewards() {
        rewards = new ArrayList<>();
        List<String[]> rows = CSVHandler.readCSV(FILE_PATH);
        for (String[] row : rows) {
            if (row.length >= 5) rewards.add(RewardTier.fromCSV(row));
        }
    }

    public List<RewardTier> getAllRewards() {
        return rewards;
    }

    public List<RewardTier> getRewardsByProject(String projectId) {
        List<RewardTier> list = new ArrayList<>();
        for (RewardTier r : rewards) {
            if (r.getProjectId().equals(projectId)) list.add(r);
        }
        return list;
    }
}
