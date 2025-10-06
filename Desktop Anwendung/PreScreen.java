import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JTextField;

public class PreScreen {

	private JFrame frame;
	private String Password = "#Medeno2016Adm";
	private JPasswordField passwordField;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PreScreen window = new PreScreen();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public PreScreen() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(Color.WHITE);
		frame.setBounds(100, 100, 625, 405);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		
		JButton btnHome = new JButton("Login");
		btnHome.setFont(new Font("Arial", Font.BOLD, 15));
		btnHome.setForeground(Color.DARK_GRAY);
		btnHome.addActionListener(new ActionListener() {
			@SuppressWarnings("deprecation")
			public void actionPerformed(ActionEvent e) {
				char[] PasswordEntered = passwordField.getPassword();
				String Password = new String(PasswordEntered);
				if(Password.compareTo("#Medeno2016Adm") == 0){
					frame.disable();
					Home screen = new Home();
					screen.setVisible(true);
				}
				else{
					JOptionPane.showMessageDialog(null, "Password falsch");
				}
			}
		});
		btnHome.setBounds(260, 255, 85, 27);
		frame.getContentPane().add(btnHome);
		
		JLabel lblPasswort = new JLabel("Passwort:");
		lblPasswort.setFont(new Font("Arial", Font.BOLD, 19));
		lblPasswort.setBounds(141, 190, 106, 41);
		frame.getContentPane().add(lblPasswort);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(284, 200, 163, 27);
		frame.getContentPane().add(passwordField);
		
		JLabel lblNewLabel_1 = new JLabel("Medeno");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 34));
		lblNewLabel_1.setBounds(243, 29, 125, 41);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\Milesa\\Pictures\\TitleScreen.jpg"));
		lblNewLabel.setBounds(0, 0, 617, 374);
		frame.getContentPane().add(lblNewLabel);
	}
}
