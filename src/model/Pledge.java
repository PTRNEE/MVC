package src.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pledge {
    private String pledgeId;
    private String userId;
    private String projectId;
    private String rewardId;     // อาจ null ถ้าไม่เลือก reward
    private double amount;
    private String timestamp;
    private String status;       // success / rejected

    // Constructor
    public Pledge(String pledgeId, String userId, String projectId, String rewardId,
                  double amount, String timestamp, String status) {
        this.pledgeId = pledgeId;
        this.userId = userId;
        this.projectId = projectId;
        this.rewardId = rewardId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.status = status;
    }

    // Factory method: แปลงจาก CSV
    public static Pledge fromCSV(String[] row) {
        String pledgeId = row[0];
        String userId = row[1];
        String projectId = row[2];
        String rewardId = row[3];
        double amount = Double.parseDouble(row[4]);
        String timestamp = row[5];
        String status = row[6];
        return new Pledge(pledgeId, userId, projectId, rewardId, amount, timestamp, status);
    }

    // แปลงกลับเป็น CSV
    public String[] toCSV() {
        return new String[]{pledgeId, userId, projectId, rewardId,
                String.valueOf(amount), timestamp, status};
    }

    // สร้าง timestamp ปัจจุบัน (สำหรับ pledge ใหม่)
    public static String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    // Getter & Setter
    public String getPledgeId() { return pledgeId; }
    public String getUserId() { return userId; }
    public String getProjectId() { return projectId; }
    public String getRewardId() { return rewardId; }
    public double getAmount() { return amount; }
    public String getTimestamp() { return timestamp; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Pledge[id=%s, user=%s, project=%s, reward=%s, amount=%.2f, time=%s, status=%s]",
                pledgeId, userId, projectId, rewardId, amount, timestamp, status);
    }
}
