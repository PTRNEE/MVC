package src.view;

import javax.swing.*;
import java.awt.*;

import src.controller.PledgeController;
import src.controller.ProjectController;
import src.controller.RewardController;

public class StatisticView extends JFrame{
    private PledgeController pledgeController;

    private JLabel lblSuccessCount;
    private JLabel lblRejectedCount;

    public StatisticView(PledgeController plc) {
        this.pledgeController = plc;

        setTitle("Pledge Statistics");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ใช้ BorderLayout แทน GridLayout
        setLayout(new BorderLayout(10, 10));

        // Panel สำหรับสถิติ
        JPanel statsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        lblSuccessCount = new JLabel("Successful Pledges: " + pledgeController.getSuccessfulCount());
        lblSuccessCount.setFont(new Font("Arial", Font.PLAIN, 16));
        lblSuccessCount.setHorizontalAlignment(SwingConstants.CENTER);

        lblRejectedCount = new JLabel("Rejected Pledges: " + pledgeController.getRejectedCount());
        lblRejectedCount.setFont(new Font("Arial", Font.PLAIN, 16));
        lblRejectedCount.setHorizontalAlignment(SwingConstants.CENTER);

        statsPanel.add(lblSuccessCount);
        statsPanel.add(lblRejectedCount);

        add(statsPanel, BorderLayout.CENTER);

        // Panel สำหรับปุ่ม Refresh
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshStats());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnRefresh);
        add(btnPanel, BorderLayout.SOUTH); // วางปุ่มด้านล่าง
    }


    // ถ้าต้องอัปเดตสถิติแบบ real-time
    public void refreshStats() {
        lblSuccessCount.setText("Successful Pledges: " + pledgeController.getSuccessfulCount());
        lblRejectedCount.setText("Rejected Pledges: " + pledgeController.getRejectedCount());
    }
}
