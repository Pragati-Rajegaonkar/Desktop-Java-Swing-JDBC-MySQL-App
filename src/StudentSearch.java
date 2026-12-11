package CollegeManagment;

import java.awt.Color;

import java.sql.*;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class StudentSearch extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentSearch frame = new StudentSearch();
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
	public StudentSearch() {
		setTitle("Student Search");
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
		
		JLabel lblNewLabel_2 = new JLabel("Roll Number");
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(79, 64, 102, 13);
		panel.add(lblNewLabel_2);
		
		JTextField SSrollnum = new JTextField();
		SSrollnum.setColumns(10);
		SSrollnum.setBounds(177, 58, 198, 20);
		panel.add(SSrollnum);
		
		JLabel lblNewLabel_3 = new JLabel("                                  Search  Student");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setBackground(new Color(240, 240, 240));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3.setBounds(0, 10, 441, 38);
		panel.add(lblNewLabel_3);
		
		JScrollPane Table1 = new JScrollPane();
		Table1.setBounds(79, 149, 296, 141);
		panel.add(Table1);
		
		JTable table = new JTable();
		Table1.setViewportView(table);
		table.setToolTipText("");
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"RollNumber", "Name", "Class"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		
		JButton btnSearchStudent = new JButton("Search");
		btnSearchStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Sturoll=SSrollnum.getText();
				DefaultTableModel model=(DefaultTableModel)table.getModel();
				
				if(Sturoll.isEmpty())
				{
					JOptionPane.showMessageDialog(StudentSearch.this, "Please enter roll number");
				}
				
				try {
					model.setRowCount(0);
					
					Connection conn=DBconnection.getConnection();
					
					String query="SELECT * FROM student WHERE ROLLNO=?";
					PreparedStatement prp=conn.prepareStatement(query);
					
					prp.setString(1, Sturoll);
					
					
					ResultSet res=prp.executeQuery();
					boolean hasresult=false;
					
					while(res.next())
					{
						hasresult=true;
						int srollno=res.getInt("ROLLNO");
						String studentrollnum=Integer.toString(srollno);
						String name=res.getString("NAME");
						String sclass=res.getString("SCLASS");
						
						String row[]= {studentrollnum,name,sclass};
						
						model.addRow(row);
						
					}
					
					if(!hasresult)
					{
						JOptionPane.showMessageDialog(StudentSearch.this, "No data Exists");
					}
					
				}
				catch(Exception ex)
				{
				JOptionPane.showMessageDialog(StudentSearch.this, ex.getMessage());
				}
			} 
		});
		btnSearchStudent.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnSearchStudent.setBackground(new Color(128, 255, 0));
		btnSearchStudent.setBounds(145, 100, 94, 20);
		panel.add(btnSearchStudent);
		
		JButton btnAdd = new JButton("Load Data");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					//Load driver
					Class.forName("com.mysql.cj.jdbc.Driver");
					//Create connection
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/xyz","root","1234");
					//Create Query
					String query = "SELECT * FROM student";
					PreparedStatement prp=con.prepareStatement(query);
					//Exicute query
					ResultSet res=prp.executeQuery();
					
					DefaultTableModel model=(DefaultTableModel)table.getModel();
					while(res.next())
					{
						int srollno=res.getInt("ROLLNO");
						String studentrollnum=Integer.toString(srollno);
						String name=res.getString("NAME");
						String sclass=res.getString("SCLASS");
						
						String row[]= {studentrollnum,name,sclass};
						
						model.addRow(row);
					}
					con.close();
					
				}catch(Exception ex)
				{
					JOptionPane.showMessageDialog(StudentSearch.this, ex.getMessage());
				}
			}
		});
		btnAdd.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnAdd.setBackground(new Color(128, 255, 0));
		btnAdd.setBounds(281, 100, 94, 20);
		panel.add(btnAdd);

	}
}
