package src.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import src.controller.PledgeController;
import src.controller.ProjectController;
import src.controller.RewardController;
import src.model.Pledge;
import src.model.Project;
import src.model.RewardTier;

public class ProjectDetailViewGUI extends JFrame{
    private Project project;
    private ProjectController projectController;
    private PledgeController pledgeController;
    private List<RewardTier> rewards;

    private JLabel lblName, lblGoal, lblCurrent, lblDeadline;
    private JProgressBar progressBar;
    private JTable rewardTable;
    private DefaultTableModel rewardTableModel;

    public ProjectDetailViewGUI(ProjectController pc, PledgeController plc, List<RewardTier> rewards, Project project) {
        this.projectController = pc;
        this.pledgeController = plc;
        this.project = project;
        this.rewards = rewards;

        setTitle("Project Detail: " + project.getName());
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Top panel - project info (แต่ละอันอยู่คนละบรรทัด)
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS)); // แนวตั้ง

        infoPanel.setBorder(BorderFactory.createTitledBorder("Project Info"));

        lblName = new JLabel("Name: " + project.getName());
        lblGoal = new JLabel("Goal: " + project.getGoalAmount());
        lblCurrent = new JLabel("Current: " + project.getCurrentAmount());
        lblDeadline = new JLabel("Deadline: " + project.getDeadline());

        infoPanel.add(lblName);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(lblGoal);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(lblCurrent);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(lblDeadline);

        add(infoPanel, BorderLayout.NORTH);

        // Center panel - ProgressBar + Reward Table
        JPanel centerPanel = new JPanel(new BorderLayout(10,10));
        progressBar = new JProgressBar(0, (int) project.getGoalAmount());
        progressBar.setValue((int) project.getCurrentAmount());
        progressBar.setStringPainted(true);
        progressBar.setPreferredSize(new Dimension(600,30));
        centerPanel.add(progressBar, BorderLayout.NORTH);

        // Reward Table
        String[] columns = {"Reward ID", "Name", "Min Amount", "Quota"};
        rewardTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // table ไม่ editable
            }
        };
        rewardTable = new JTable(rewardTableModel);
        JScrollPane scrollPane = new JScrollPane(rewardTable);
        scrollPane.setPreferredSize(new Dimension(600, 250));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        refreshRewardTable();

        // Bottom panel - Pledge button
        JButton btnPledge = new JButton("Pledge Selected Reward");
        btnPledge.addActionListener(e -> pledgeSelectedReward());
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnPledge);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void refreshRewardTable() {
        rewardTableModel.setRowCount(0);
        for (RewardTier r : rewards) {
            if (r.getProjectId().equals(project.getProjectId())) {
                rewardTableModel.addRow(new Object[]{
                        r.getRewardId(),
                        r.getName(),
                        r.getMinAmount(),
                        r.getQuota()
                });
            }
        }
    }

    private void pledgeSelectedReward() {
        int selectedRow = rewardTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a reward!");
            return;
        }

        String rewardId = (String) rewardTableModel.getValueAt(selectedRow, 0);
        String userId = JOptionPane.showInputDialog(this, "Enter your User ID:");
        if (userId == null || userId.isEmpty()) return;

        String amountStr = JOptionPane.showInputDialog(this, "Enter pledge amount:");
        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
            return;
        }

        // สร้าง pledgeId แบบเรียงเลขสวย P001, P002, …
        String pledgeId = pledgeController.generateNextPledgeId();

        boolean success = pledgeController.createPledge(pledgeId, userId, project.getProjectId(), rewardId, amount);

        if (success) {
            JOptionPane.showMessageDialog(this, "Pledge successful!");
            // รีโหลด project info หลังจาก pledge
            project = projectController.getProjectById(project.getProjectId());
        } else {
            JOptionPane.showMessageDialog(this, "Pledge rejected! Check rules.");
        }

        // Refresh UI
        lblCurrent.setText("Current: " + project.getCurrentAmount());
        progressBar.setMaximum((int) project.getGoalAmount());
        progressBar.setValue((int) project.getCurrentAmount());
        refreshRewardTable();
    }

    public JTable getRewardTable() {
        return rewardTable;
    }
}
