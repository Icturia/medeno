import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Home extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Home frame = new Home();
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
	public Home() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0x1a237e));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNeuenFragebogenErstellen = new JButton("Neuen Fragebogen erstellen");
		btnNeuenFragebogenErstellen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				NewQuestionaire write = new NewQuestionaire();
				write.setVisible(true);
			}
		});
		btnNeuenFragebogenErstellen.setFont(new Font("Arial", Font.BOLD, 15));
		btnNeuenFragebogenErstellen.setForeground(Color.DARK_GRAY);
		btnNeuenFragebogenErstellen.setBounds(0, 95, 434, 48);
		contentPane.add(btnNeuenFragebogenErstellen);
		
		JButton btnFragebgenAuslesen = new JButton("Fragebogen auslesen");
		btnFragebgenAuslesen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DownloadQuestionaire read = new DownloadQuestionaire();
				read.setVisible(true);
			}
		});
		btnFragebgenAuslesen.setFont(new Font("Arial", Font.BOLD, 15));
		btnFragebgenAuslesen.setForeground(Color.DARK_GRAY);
		btnFragebgenAuslesen.setBounds(0, 173, 434, 48);
		contentPane.add(btnFragebgenAuslesen);
		
		JLabel lblMedeno = new JLabel("Medeno");
		lblMedeno.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 28));
		lblMedeno.setForeground(Color.WHITE);
		lblMedeno.setBounds(10, 11, 175, 42);
		contentPane.add(lblMedeno);
		
		JLabel lblMediennutzungsforschungAdministratorebene = new JLabel("Mediennutzungsforschung - Administratorebene");
		lblMediennutzungsforschungAdministratorebene.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
		lblMediennutzungsforschungAdministratorebene.setForeground(Color.WHITE);
		lblMediennutzungsforschungAdministratorebene.setBounds(10, 53, 424, 31);
		contentPane.add(lblMediennutzungsforschungAdministratorebene);
	}

}
