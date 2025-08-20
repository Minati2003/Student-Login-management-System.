import java.awt.EventQueue;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class regesteredstudents extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				regesteredstudents frame = new regesteredstudents();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public regesteredstudents() {
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setBounds(100, 100, 700, 450);
	    contentPane = new JPanel();
	    contentPane.setLayout(null);
	    setContentPane(contentPane);

	    JPanel panel = new JPanel();
	    panel.setBackground(new Color(128, 255, 255));
	    panel.setBounds(0, 0, 697, 423);
	    panel.setLayout(null);
	    contentPane.add(panel);

	    JPanel panel_1 = new JPanel();
	    panel_1.setLayout(null);
	    panel_1.setBackground(new Color(39, 216, 101));
	    panel_1.setBounds(0, 0, 187, 414);
	    panel.add(panel_1);

	    JButton btnNewButton = new JButton("Add new student");
	    btnNewButton.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		setVisible(false);
	    		new adminhome().setVisible(true);
	    	}
	    });
	    btnNewButton.setFont(new Font("SimSun", Font.BOLD, 11));
	    btnNewButton.setBounds(10, 56, 167, 21);
	    panel_1.add(btnNewButton);

	    JButton btnNewButton_1 = new JButton("Insert new result");
	    btnNewButton_1.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		setVisible(false);
	    		new newresult().setVisible(true);
	    	}
	    });
	    btnNewButton_1.setFont(new Font("SimSun", Font.BOLD, 11));
	    btnNewButton_1.setBounds(10, 102, 167, 21);
	    panel_1.add(btnNewButton_1);

	    JButton btnNewButton_2 = new JButton("Registered students");
	    btnNewButton_2.setForeground(Color.RED);
	    btnNewButton_2.setFont(new Font("SimSun", Font.BOLD, 11));
	    btnNewButton_2.setBounds(10, 146, 167, 21);
	    panel_1.add(btnNewButton_2);

	    JButton btnNewButton_3 = new JButton("All students results");
	    btnNewButton_3.setFont(new Font("SimSun", Font.BOLD, 11));
	    btnNewButton_3.setBounds(10, 185, 167, 21);
	    panel_1.add(btnNewButton_3);

	    JButton btnNewButton_4 = new JButton("Log out");
	    btnNewButton_4.setFont(new Font("SimSun", Font.BOLD, 10));
	    btnNewButton_4.setBounds(34, 345, 95, 21);
	    panel_1.add(btnNewButton_4);

	    JScrollPane scrollPane = new JScrollPane();
	    scrollPane.setBounds(197, 10, 490, 400);
	    panel.add(scrollPane);

	    table = new JTable();
	    scrollPane.setViewportView(table);

	    btnNewButton_2.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            loadRegisteredStudents();
	        }
	    });

	    loadRegisteredStudents();
	}
	private void loadRegisteredStudents() {
		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/srm", "root", "2580");
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("SELECT * FROM student");
			table.setModel(DbUtils.resultSetToTableModel(rs));
			con.close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
		}
	}
}
