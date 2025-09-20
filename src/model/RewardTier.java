package src.model;

import src.model.RewardTier;

public class RewardTier {
    private String rewardId;
    private String projectId;   // FK ไปที่ Project
    private String name;
    private double minAmount;
    private int quota;

    // Constructor
    public RewardTier(String rewardId, String projectId, String name, double minAmount, int quota) {
        this.rewardId = rewardId;
        this.projectId = projectId;
        this.name = name;
        this.minAmount = minAmount;
        this.quota = quota;
    }

    // Factory method: แปลงจาก CSV row
    public static RewardTier fromCSV(String[] row) {
        String rewardId = row[0];
        String projectId = row[1];
        String name = row[2];
        double minAmount = Double.parseDouble(row[3]);
        int quota = Integer.parseInt(row[4]);
        return new RewardTier(rewardId, projectId, name, minAmount, quota);
    }

    // แปลงกลับเป็น String[] (สำหรับเขียนลง CSV)
    public String[] toCSV() {
        return new String[]{
            rewardId, 
            projectId, 
            name, 
            String.valueOf(minAmount), 
            String.valueOf(quota)
        };
    }

    // Getter & Setter
    public String getRewardId() { return rewardId; }
    public String getProjectId() { return projectId; }
    public String getName() { return name; }
    public double getMinAmount() { return minAmount; }
    public int getQuota() { return quota; }

    public void setQuota(int quota) { this.quota = quota; }

    @Override
    public String toString() {
        return String.format("Reward[id=%s, project=%s, name=%s, min=%.2f, quota=%d]",
                rewardId, projectId, name, minAmount, quota);
    }
}
