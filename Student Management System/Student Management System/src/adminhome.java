import java.awt.EventQueue;
import java.sql.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class adminhome extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtroll;
	private JTextField txtname;
	private JTextField txtfather;

	
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					adminhome frame = new adminhome();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public adminhome() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(128, 255, 255));
		panel.setBounds(0, 0, 696, 424);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(39, 216, 101));
		panel_1.setBounds(0, 0, 187, 414);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnNewButton = new JButton("Add new sudent");
		btnNewButton.setForeground(new Color(255, 0, 0));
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
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new regesteredstudents().setVisible(true);
			}
		});
		btnNewButton_2.setFont(new Font("SimSun", Font.BOLD, 11));
		btnNewButton_2.setBounds(10, 146, 167, 21);
		panel_1.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("All students results");
		btnNewButton_3.setFont(new Font("SimSun", Font.BOLD, 11));
		btnNewButton_3.setBounds(10, 185, 167, 21);
		panel_1.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Log out");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new index().setVisible(true);
			}
		});
		btnNewButton_4.setFont(new Font("SimSun", Font.BOLD, 10));
		btnNewButton_4.setBounds(34, 345, 95, 21);
		panel_1.add(btnNewButton_4);
		
		JLabel lblNewLabel = new JLabel("Coursse Name");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 11));
		lblNewLabel.setBounds(237, 40, 84, 32);
		panel.add(lblNewLabel);
		
		JComboBox comcourse = new JComboBox();
		comcourse.setModel(new DefaultComboBoxModel(new String[] {"Select", "MCA"}));
		comcourse.setBounds(345, 46, 90, 21);
		panel.add(comcourse);
		
		JLabel lblNewLabel_1 = new JLabel("Roll Number");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabel_1.setBounds(237, 98, 84, 21);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Name");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabel_2.setBounds(237, 129, 84, 21);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Gender");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabel_3.setBounds(237, 160, 84, 21);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Father's name");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabel_4.setBounds(236, 191, 85, 21);
		panel.add(lblNewLabel_4);
		
		txtroll = new JTextField();
		txtroll.setBounds(339, 99, 207, 19);
		panel.add(txtroll);
		txtroll.setColumns(10);
		
		txtname = new JTextField();
		txtname.setColumns(10);
		txtname.setBounds(339, 129, 207, 19);
		panel.add(txtname);
		
		txtfather = new JTextField();
		txtfather.setColumns(10);
		txtfather.setBounds(339, 192, 207, 19);
		panel.add(txtfather);
		
		JComboBox comgender = new JComboBox();
		comgender.setModel(new DefaultComboBoxModel(new String[] {"Select", "Male", "Female", "Others"}));
		comgender.setBounds(345, 160, 90, 21);
		panel.add(comgender);
		
		JButton btnNewButton_5 = new JButton("Create");
		btnNewButton_5.setFont(new Font("Times New Roman", Font.BOLD, 12));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String course = (String)comcourse.getSelectedItem();
				String roll = txtroll.getText();
				String name = txtname.getText();
				String gender = (String)comgender.getSelectedItem();
				String father = txtfather.getText();
				
				try {
				    Class.forName("com.mysql.cj.jdbc.Driver");
				    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/srm", "root", "2580");
				    PreparedStatement ps = con.prepareStatement("INSERT INTO student (rollNo, Course, Name, Gender, Father_name) VALUES (?, ?, ?, ?, ?)");
				    ps.setString(1, roll);
				    ps.setString(2, course);
				    ps.setString(3, name);
				    ps.setString(4, gender);
				    ps.setString(5, father);
				    ps.executeUpdate();
				    javax.swing.JOptionPane.showMessageDialog(null, "Student added successfully!");
				    txtroll.setText("");
				    txtname.setText("");
				    txtfather.setText("");
				    comcourse.setSelectedIndex(0);
				    comgender.setSelectedIndex(0);
				    setVisible(false);
				    new adminhome().setVisible(true);
				    ps.close();
				    con.close();
				} catch (Exception ex) {
				    JOptionPane.showMessageDialog(null, "This roll no is already existed...!");
				    setVisible(false);
				    new adminhome().setVisible(true);
				}

			}
		});
		btnNewButton_5.setBounds(339, 246, 85, 21);
		panel.add(btnNewButton_5);
	}
}
