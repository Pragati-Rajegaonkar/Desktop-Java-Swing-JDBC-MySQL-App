package CollegeManagment;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminPage frame = new AdminPage();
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
	public AdminPage() {
		setTitle("Admin");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 470, 374);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(111, 49, 111));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(111, 49, 111));
		panel.setBounds(0, 0, 456, 337);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(0, 0, 456, 41);
		panel_1.setBackground(new Color(228, 200, 230));
		panel.add(panel_1);
		
		JLabel lblNewLabel = new JLabel("ADMIN PAGE");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 17));
		panel_1.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Add Student");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddStudent adstu=new AddStudent();
				adstu.show();
				dispose();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 8));
		btnNewButton.setBounds(53, 107, 110, 20);
		panel.add(btnNewButton);
		
		JButton btnDeleteStudent = new JButton("Delete Student");
		btnDeleteStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Delete delete=new Delete();
				delete.show();
				dispose();
			}
		});
		btnDeleteStudent.setFont(new Font("Tahoma", Font.BOLD, 8));
		btnDeleteStudent.setBounds(53, 168, 110, 20);
		panel.add(btnDeleteStudent);
		
		JButton btnStudent = new JButton("Search student");
		btnStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				StudentSearch stuserch=new StudentSearch();
				stuserch.show();
				dispose();
			}
		});
		btnStudent.setFont(new Font("Tahoma", Font.BOLD, 8));
		btnStudent.setBounds(53, 223, 110, 20);
		panel.add(btnStudent);
		
		JButton btnUpdateStudent = new JButton("Update student");
		btnUpdateStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UpdateStudent upstu=new UpdateStudent();
				upstu.show();
				dispose();
			}
		});
		btnUpdateStudent.setFont(new Font("Tahoma", Font.BOLD, 8));
		btnUpdateStudent.setBounds(53, 271, 110, 20);
		panel.add(btnUpdateStudent);

	}

}
