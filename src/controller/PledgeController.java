package src.controller;

import java.util.*;

import src.model.Pledge;
import src.model.Project;
import src.model.RewardTier;
import src.util.CSVHandler;

public class PledgeController {
    private List<Pledge> pledges;
    private final String FILE_PATH = "data/pledges.csv";

    private ProjectController projectController;
    private List<RewardTier> rewards;

    private int successfulCount = 0;
    private int rejectedCount = 0;

    public PledgeController(ProjectController projectController, List<RewardTier> rewards) {
        this.projectController = projectController;
        this.rewards = rewards;
        loadPledges();
    }

    // โหลด pledges จาก CSV
    private void loadPledges() {
        pledges = new ArrayList<>();
        List<String[]> rows = CSVHandler.readCSV(FILE_PATH);
        successfulCount = 0;
        rejectedCount = 0;
        for (String[] row : rows) {
            if (row.length >= 7) {
                Pledge p = Pledge.fromCSV(row);
                pledges.add(p);
                if ("success".equalsIgnoreCase(p.getStatus())) successfulCount++;
                if ("rejected".equalsIgnoreCase(p.getStatus())) rejectedCount++;
            }
        }
    }

    public String generateNextPledgeId() {
        int max = pledges.stream()
                        .map(Pledge::getPledgeId)
                        .map(id -> Integer.parseInt(id.substring(1))) // ตัด 'P'
                        .max(Integer::compare)
                        .orElse(0);
        return String.format("P%03d", max + 1); // P001, P002 ...
    }

    // เขียน pledges กลับ CSV
    private void savePledges() {
        List<String[]> data = new ArrayList<>();
        for (Pledge p : pledges) {
            data.add(p.toCSV());
        }
        CSVHandler.writeCSV(FILE_PATH, data,
                "pledge_id,user_id,project_id,reward_id,amount,timestamp,status");
    }

    // สร้าง pledge ใหม่ (ตรวจสอบ business rules)
    public boolean createPledge(String pledgeId, String userId, String projectId,
                                String rewardId, double amount) {

        Project project = projectController.getProjectById(projectId);
        if (project == null) return false;

        // ตรวจสอบ reward ถ้าเลือก
        RewardTier reward = null;
        if (rewardId != null && !rewardId.isEmpty()) {
            for (RewardTier r : rewards) {
                if (r.getRewardId().equals(rewardId) && r.getProjectId().equals(projectId)) {
                    reward = r;
                    break;
                }
            }
            if (reward == null || reward.getQuota() <= 0 || amount < reward.getMinAmount()) {
                // ไม่ผ่านกติกา
                Pledge p = new Pledge(pledgeId, userId, projectId, rewardId, amount, Pledge.now(), "rejected");
                pledges.add(p);
                rejectedCount++;   // อัปเดต counter
                savePledges();
                return false;
            }
        }

        // สร้าง pledge สำเร็จ
        Pledge p = new Pledge(pledgeId, userId, projectId, rewardId, amount, Pledge.now(), "success");
        pledges.add(p);
        successfulCount++;  // อัปเดต counter

        // อัปเดตยอด project
        projectController.updateCurrentAmount(projectId, amount);

        // ลด quota reward
        if (reward != null) {
            reward.setQuota(reward.getQuota() - 1);
        }

        savePledges();
        return true;
    }

    // ดึง pledge ทั้งหมด
    public List<Pledge> getAllPledges() {
        return pledges;
    }

    // นับ pledge success / rejected
    public Map<String, Long> getStatistics() {
        Map<String, Long> stats = new HashMap<>();
        long success = pledges.stream().filter(p -> p.getStatus().equalsIgnoreCase("success")).count();
        long rejected = pledges.stream().filter(p -> p.getStatus().equalsIgnoreCase("rejected")).count();
        stats.put("success", success);
        stats.put("rejected", rejected);
        return stats;
    }

    public int getSuccessfulCount() {
        return successfulCount;
    }

    public int getRejectedCount() {
        return rejectedCount;
    }

    // หรือใช้แบบ dynamic จาก CSV
    public void refreshCounts() {
        successfulCount = (int) pledges.stream().filter(p -> p.getStatus().equalsIgnoreCase("success")).count();
        rejectedCount = (int) pledges.stream().filter(p -> p.getStatus().equalsIgnoreCase("rejected")).count();
    }
}
