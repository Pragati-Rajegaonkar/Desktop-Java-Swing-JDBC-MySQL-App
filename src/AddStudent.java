package CollegeManagment;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class AddStudent extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Sname;
	private JTextField Sclass;
	private JTextField SSrollnum;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddStudent frame = new AddStudent();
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
	public AddStudent() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 455, 337);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(111, 49, 111));
		panel.setForeground(new Color(0, 0, 0));
		panel.setBounds(0, 0, 441, 300);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Student Name");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setBounds(76, 81, 102, 20);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Class");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1.setBounds(76, 121, 102, 13);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Room Number");
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(76, 162, 102, 13);
		panel.add(lblNewLabel_2);
		
		Sname = new JTextField();
		Sname.setBounds(174, 79, 198, 22);
		panel.add(Sname);
		Sname.setColumns(10);
		
		Sclass = new JTextField();
		Sclass.setColumns(10);
		Sclass.setBounds(174, 121, 198, 20);
		panel.add(Sclass);
		
		SSrollnum = new JTextField();
		SSrollnum.setColumns(10);
		SSrollnum.setBounds(174, 156, 198, 20);
		panel.add(SSrollnum);
		
		JButton btnNewButton = new JButton("Add Student");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String  name=Sname.getText();
				String  sclass=Sclass.getText();
				String  rolnum=SSrollnum.getText();
				
				int srolnum=Integer.parseInt(rolnum);
				
				try {
					
					Connection conn=DBconnection.getConnection();
					
					String query="INSERT INTO  student (NAME, SCLASS, ROLLNO) VALUES (?,?,?)";
					
					PreparedStatement prp=conn.prepareStatement(query);
					
					prp.setString(1,name);
					prp.setString(2, sclass);
					prp.setInt(3,srolnum);
					
					prp.executeUpdate();
					
					JOptionPane.showMessageDialog(AddStudent.this,"data inserted");
					
					
				}catch(Exception ex) {
				JOptionPane.showMessageDialog(AddStudent.this, ex.getMessage());
				}
			}
		});
		btnNewButton.setBackground(new Color(128, 255, 0));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnNewButton.setBounds(174, 200, 120, 28);
		panel.add(btnNewButton);
		
		JLabel lblNewLabel_3 = new JLabel("                                  Add  Student");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setBackground(new Color(240, 240, 240));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3.setBounds(0, 10, 441, 38);
		panel.add(lblNewLabel_3);

	}
}
