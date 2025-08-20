import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class studentindex extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    studentindex frame = new studentindex();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public studentindex() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 450);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(128, 255, 255));
        panel.setBounds(0, 0, 696, 423);
        contentPane.add(panel);
        panel.setLayout(null);

        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setIcon(new ImageIcon("C:\\Users\\gjatm\\OneDrive\\Desktop\\picture for hackathon\\student.jpeg"));
        lblNewLabel.setBounds(230, 24, 177, 180);
        panel.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("ENTER YOUR ROLL NUMBER");
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 11));
        lblNewLabel_1.setBounds(230, 236, 177, 22);
        panel.add(lblNewLabel_1);

        textField = new JTextField();
        textField.setBounds(230, 271, 177, 22);
        panel.add(textField);
        textField.setColumns(10);

        JButton btnNewButton = new JButton("Search");
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnNewButton.setBounds(230, 311, 85, 21);
        panel.add(btnNewButton);

        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new index().setVisible(true);
            }
        });
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnBack.setBounds(322, 311, 85, 21);
        panel.add(btnBack);

        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String rollNo = textField.getText().trim();
                if (rollNo.isEmpty()) {
                    JOptionPane.showMessageDialog(studentindex.this, "Please enter a roll number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String url = "jdbc:mysql://localhost:3306/srm";
                String username = "root";
                String password = "2580";

                Connection conn = null;
                PreparedStatement stmt = null;
                ResultSet rs = null;

                try {
                    conn = DriverManager.getConnection(url, username, password);

                    String query = "SELECT rollNo, java, mlup, dsc, cisco, cloud_practioner FROM result WHERE rollNo = ?";
                    stmt = conn.prepareStatement(query);
                    stmt.setString(1, rollNo);
                    rs = stmt.executeQuery();

                    if (rs.next()) {
                        int javaMarks = rs.getInt("java");
                        int mlupMarks = rs.getInt("mlup");
                        int dscMarks = rs.getInt("dsc");
                        int ciscoMarks = rs.getInt("cisco");
                        int cloudMarks = rs.getInt("cloud_practioner");

                        int totalMarks = javaMarks + mlupMarks + dscMarks + ciscoMarks + cloudMarks;

                        double percentage = (totalMarks / 500.0) * 100;

                        String grade;
                        if (percentage >= 90) {
                            grade = "O";
                        } else if (percentage >= 80) {
                            grade = "E";
                        } else if (percentage >= 70) {
                            grade = "A";
                        } else if (percentage >= 60) {
                            grade = "B";
                        } else if (percentage >= 50) {
                            grade = "C";
                        } else if (percentage >= 30) {
                            grade = "D";
                        } else {
                            grade = "F";
                        }

                        String resultMessage = String.format(
                            "Roll Number: %s\nJava: %d/20\nMLUP: %d/20\nDSC: %d/20\nCisco: %d/20\nCloud Practioner: %d/20\nTotal Marks: %d/100\nPercentage: %.2f%%\nGrade: %s",
                            rollNo, javaMarks, mlupMarks, dscMarks, ciscoMarks, cloudMarks, totalMarks, percentage, grade
                        );
                        JOptionPane.showMessageDialog(studentindex.this, resultMessage, "Student Result", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(studentindex.this, "Enter a correct roll number.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(studentindex.this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    try {
                        if (rs != null) rs.close();
                        if (stmt != null) stmt.close();
                        if (conn != null) conn.close();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });
    }
}