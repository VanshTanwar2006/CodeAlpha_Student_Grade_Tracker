import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class StudentGradeTrackerUI extends JFrame {
    private ArrayList<Double> grades = new ArrayList<>();
    
    // UI Elements
    private JTextField gradeInput;
    private DefaultListModel<String> listModel;
    private JList<String> gradeList;
    private JLabel lblTotal, lblAverage, lblHighest, lblLowest;

    public StudentGradeTrackerUI() {
        // Window Configuration
        setTitle("CodeAlpha - Student Grade Tracker");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout(10, 10));

        // 1. Top Panel (Input Area)
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Grade"));
        
        gradeInput = new JTextField(8);
        JButton btnAdd = new JButton("Add Grade");
        JButton btnReset = new JButton("Reset All");
        
        inputPanel.add(new JLabel("Enter Marks: "));
        inputPanel.add(gradeInput);
        inputPanel.add(btnAdd);
        inputPanel.add(btnReset);

        // 2. Center Panel (Display List of Entered Grades)
        listModel = new DefaultListModel<>();
        gradeList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(gradeList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Entered Grades"));

        // 3. Bottom Panel (Stats Dashboard)
        JPanel statsPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Performance Stats"));
        statsPanel.setBackground(new Color(245, 245, 245));

        lblTotal = new JLabel(" Total Students: 0");
        lblAverage = new JLabel(" Average Score: 0.00");
        lblHighest = new JLabel(" Highest Score: N/A");
        lblLowest = new JLabel(" Lowest Score: N/A");

        // Enhancing font visibility
        Font labelFont = new Font("Arial", Font.BOLD, 13);
        lblTotal.setFont(labelFont);
        lblAverage.setFont(labelFont);
        lblHighest.setFont(labelFont);
        lblLowest.setFont(labelFont);

        statsPanel.add(lblTotal);
        statsPanel.add(lblAverage);
        statsPanel.add(lblHighest);
        statsPanel.add(lblLowest);

        // Layout Assembly
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(statsPanel, BorderLayout.SOUTH);

        // --- BUTTON LOGIC ---

        // Add Button Action
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double val = Double.parseDouble(gradeInput.getText().trim());
                    if (val < 0 || val > 100) {
                        JOptionPane.showMessageDialog(null, "Please enter marks between 0 and 100.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    grades.add(val);
                    listModel.addElement("Student " + grades.size() + ":  " + val);
                    gradeInput.setText(""); // clear input box
                    updateStats();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid numeric value.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Reset Button Action
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                grades.clear();
                listModel.clear();
                lblTotal.setText(" Total Students: 0");
                lblAverage.setText(" Average Score: 0.00");
                lblHighest.setText(" Highest Score: N/A");
                lblLowest.setText(" Lowest Score: N/A");
                gradeInput.setText("");
            }
        });
    }

    // Calculation Engine
    private void updateStats() {
        if (grades.isEmpty()) return;

        double sum = 0;
        double max = grades.get(0);
        double min = grades.get(0);

        for (double g : grades) {
            sum += g;
            if (g > max) max = g;
            if (g < min) min = g;
        }

        double avg = sum / grades.size();

        // Updating live labels on UI
        lblTotal.setText(" Total Students: " + grades.size());
        lblAverage.setText(String.format(" Average Score: %.2f", avg));
        lblHighest.setText(" Highest Score: " + max);
        lblLowest.setText(" Lowest Score: " + min);
    }

    public static void main(String[] args) {
        // Running GUI in Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StudentGradeTrackerUI().setVisible(true);
            }
        });
    }
}