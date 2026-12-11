package CollegeManagment;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;

public class Delete extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Delete frame = new Delete();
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
	public Delete() {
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
		
		JButton btnNewButton = new JButton("Delete Student");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Sturoll=SSrollnum.getText();
				
				int roll=Integer.parseInt(Sturoll);
				
				try {
					Connection conn=DBconnection.getConnection();
					
					String query="DELETE FROM student WHERE ROLLNO=?";
					PreparedStatement prp=conn.prepareStatement(query);
					
					prp.setString(1, Sturoll);
					prp.executeUpdate();
					JOptionPane.showMessageDialog(Delete.this, "delete sucessfull");
					
				}catch(Exception ex)
				{
					JOptionPane.showMessageDialog(Delete.this, ex.getMessage());
				}
			}
		});
		btnNewButton.setBackground(new Color(255, 0, 0));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnNewButton.setBounds(262, 106, 111, 20);
		panel.add(btnNewButton);
		
		JLabel lblNewLabel_3 = new JLabel("                                  Delete  Student");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setBackground(new Color(240, 240, 240));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_3.setBounds(0, 10, 441, 38);
		panel.add(lblNewLabel_3);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(79, 149, 296, 141);
		panel.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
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
		
		JButton btnSearchStudent = new JButton("Search Student");
		btnSearchStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Sturoll=SSrollnum.getText();
				DefaultTableModel model=(DefaultTableModel)table.getModel();
				
				if(Sturoll.isEmpty())
				{
					JOptionPane.showMessageDialog(Delete.this, "Please enter roll number");
				}
				
				try {
					model.setRowCount(0);
					
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/xyz","root","1234");
					
					String query="SELECT * FROM student WHERE ID=?";
					PreparedStatement prp=conn.prepareStatement(query);
					
					prp.setString(1, Sturoll);
					
					
					ResultSet res=prp.executeQuery();
					boolean hasresult=false;
					
					while(res.next())
					{
						hasresult=true;
						int srollno=res.getInt("ID");
						String studentrollnum=Integer.toString(srollno);
						int rollnoum=res.getInt("rollnum");
						String roll=Integer.toString(rollnoum);
						String add=res.getString("Address");
						
						String row[]= {studentrollnum,roll,add};
						
						model.addRow(row);
						
					}
					
					if(!hasresult)
					{
						JOptionPane.showMessageDialog(Delete.this, "No data Exists");
					}
					
				}
				catch(Exception ex)
				{
				JOptionPane.showMessageDialog(Delete.this, ex.getMessage());
				}

			}
		});
		btnSearchStudent.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnSearchStudent.setBackground(new Color(128, 255, 0));
		btnSearchStudent.setBounds(79, 106, 120, 20);
		panel.add(btnSearchStudent);

	}
}
