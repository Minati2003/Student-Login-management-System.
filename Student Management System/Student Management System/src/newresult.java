import java.awt.EventQueue;
import java.sql.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.SQLIntegrityConstraintViolationException;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class newresult extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtjava;
	private JTextField txtmlup;
	private JTextField txtdsc;
	private JTextField txtcisco;
	private JTextField txtcloud;
	private JTextField textField_5;
	private JTextField txtroll;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					newresult frame = new newresult();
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
	public newresult() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(128, 255, 255));
		panel.setBounds(0, 0, 697, 424);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setBackground(new Color(39, 216, 101));
		panel_1.setBounds(0, 0, 187, 414);
		panel.add(panel_1);
		
		JButton btnNewButton = new JButton("Add new sudent");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new adminhome().setVisible(true);;
			}
		});
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setFont(new Font("SimSun", Font.BOLD, 11));
		btnNewButton.setBounds(10, 56, 167, 21);
		panel_1.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Insert new result");
		btnNewButton_1.setForeground(new Color(255, 0, 0));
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
		
		JLabel lblNewLabel = new JLabel("Regd no.");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabel.setBounds(241, 33, 86, 23);
		panel.add(lblNewLabel);
		
		JLabel lblJava = new JLabel("JAVA");
		lblJava.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblJava.setBounds(241, 89, 86, 23);
		panel.add(lblJava);
		
		JLabel lblMlup = new JLabel("MLUP");
		lblMlup.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblMlup.setBounds(241, 124, 86, 23);
		panel.add(lblMlup);
		
		JLabel lblDsc = new JLabel("DSC");
		lblDsc.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblDsc.setBounds(241, 157, 86, 23);
		panel.add(lblDsc);
		
		JLabel lblCisco = new JLabel("CISCO");
		lblCisco.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblCisco.setBounds(241, 190, 86, 23);
		panel.add(lblCisco);
		
		JLabel lblCloud = new JLabel("Cloud practioner");
		lblCloud.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblCloud.setBounds(241, 223, 86, 23);
		panel.add(lblCloud);
		
		txtjava = new JTextField();
		txtjava.setBounds(364, 91, 96, 19);
		panel.add(txtjava);
		txtjava.setColumns(10);
		
		txtmlup = new JTextField();
		txtmlup.setColumns(10);
		txtmlup.setBounds(364, 126, 96, 19);
		panel.add(txtmlup);
		
		txtdsc = new JTextField();
		txtdsc.setColumns(10);
		txtdsc.setBounds(364, 159, 96, 19);
		panel.add(txtdsc);
		
		txtcisco = new JTextField();
		txtcisco.setColumns(10);
		txtcisco.setBounds(364, 188, 96, 19);
		panel.add(txtcisco);
		
		txtcloud = new JTextField();
		txtcloud.setColumns(10);
		txtcloud.setBounds(364, 225, 96, 19);
		panel.add(txtcloud);
		
		txtroll = new JTextField();
		txtroll.setBounds(364, 35, 206, 19);
		panel.add(txtroll);
		txtroll.setColumns(10);
		
		JButton btnNewButton_5 = new JButton("Save");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 String rollNo = txtroll.getText();
			        String java = txtjava.getText();
			        String mlup = txtmlup.getText();
			        String dsc = txtdsc.getText();
			        String cisco = txtcisco.getText();
			        String cloud = txtcloud.getText();

			        try {
			            Class.forName("com.mysql.cj.jdbc.Driver");
			            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/srm", "root", "2580");

			            PreparedStatement ps = con.prepareStatement(
			                "INSERT INTO result (rollNo, java, mlup, dsc, cisco, cloud_practioner) VALUES (?, ?, ?, ?, ?, ?)"
			            );
			            ps.setString(1, rollNo);
			            ps.setInt(2, Integer.parseInt(java));
			            ps.setInt(3, Integer.parseInt(mlup));
			            ps.setInt(4, Integer.parseInt(dsc));
			            ps.setInt(5, Integer.parseInt(cisco));
			            ps.setInt(6, Integer.parseInt(cloud));

			            ps.executeUpdate();
			            javax.swing.JOptionPane.showMessageDialog(null, "Result saved successfully!");
			            txtroll.setText("");
			            txtjava.setText("");
			            txtmlup.setText("");
			            txtdsc.setText("");
			            txtcisco.setText("");
			            txtcloud.setText("");

			            ps.close();
			            con.close();
			        } catch (SQLIntegrityConstraintViolationException ex) {
			            javax.swing.JOptionPane.showMessageDialog(null, "Roll number already has a result.");
			        } catch (Exception ex) {
			            ex.printStackTrace();
			            javax.swing.JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
			        }
			    }
			});
		btnNewButton_5.setBackground(new Color(0, 0, 255));
		btnNewButton_5.setFont(new Font("Times New Roman", Font.BOLD, 12));
		btnNewButton_5.setBounds(364, 264, 85, 21);
		panel.add(btnNewButton_5);

	}

}
