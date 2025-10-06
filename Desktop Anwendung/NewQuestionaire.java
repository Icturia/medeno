import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicBorders.RadioButtonBorder;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Label;

import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class NewQuestionaire extends JFrame {

	private JPanel contentPane;
	private JTextField TexFielQues;
	public JRadioButton RadioButtonR;
	public JRadioButton RadioButtonE;
	public String Tog;
	public int anzahl = 0;
	public int currQuest = 0;
	public JTextField Fragenfeld;
	public JTextField TX1;
	public JTextField TX2;
	public JTextField TX3;
	public JTextField TX4;
	public JTextField TX5;
	public JTextField TX6;
	public JTextField TX7;
	public JTextField TX8;
	public JTextField TX9;
	public JTextField TX10;
	public JRadioButton RadioButtonFreitext;
	public JRadioButton RadioButtonSingle;
	public JRadioButton RadioButtonMult;
	public JLabel labelFrage;
	public JButton JButtonNext;
	public JButton buttonAbschicken;
	public JButton btnFrageStellen;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					NewQuestionaire frame = new NewQuestionaire();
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
	public NewQuestionaire() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 600);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0x1a237e));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblMedeno = new JLabel("Medeno");
		lblMedeno.setForeground(Color.WHITE);
		lblMedeno.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 28));
		lblMedeno.setBounds(23, 11, 191, 52);
		contentPane.add(lblMedeno);
		
		JLabel lblWelcheArtFragebogen = new JLabel("Welche Art Fragebogen wollen Sie erstellen?");
		lblWelcheArtFragebogen.setForeground(new Color(255, 255, 255));
		lblWelcheArtFragebogen.setFont(new Font("Arial", Font.BOLD, 17));
		lblWelcheArtFragebogen.setBounds(34, 118, 377, 41);
		contentPane.add(lblWelcheArtFragebogen);
		
		RadioButtonE = new JRadioButton("Eventbezogener Fragebogen");
		RadioButtonE.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(RadioButtonR.isSelected() == true){
					RadioButtonR.setSelected(false);
				}
			}
		});
		RadioButtonE.setFont(new Font("Arial", Font.BOLD, 15));
		RadioButtonE.setBackground(new Color(0x1a237e));
		RadioButtonE.setForeground(Color.WHITE);
		RadioButtonE.setBounds(94, 194, 247, 41);
		contentPane.add(RadioButtonE);
		
		RadioButtonR = new JRadioButton("Einfache Umfrage");
		RadioButtonR.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(RadioButtonE.isSelected() == true){
					RadioButtonE.setSelected(false);
				}
			}
		});
		RadioButtonR.setBackground(new Color(0x1a237e));
		RadioButtonR.setForeground(Color.WHITE);
		RadioButtonR.setFont(new Font("Arial", Font.BOLD, 15));
		RadioButtonR.setBounds(397, 194, 165, 41);
		contentPane.add(RadioButtonR);
		
		JLabel lblWievieleFragenSoll = new JLabel("Wieviele Fragen soll der Fragebogen haben?");
		lblWievieleFragenSoll.setForeground(Color.WHITE);
		lblWievieleFragenSoll.setFont(new Font("Arial", Font.BOLD, 17));
		lblWievieleFragenSoll.setBounds(79, 280, 377, 41);
		contentPane.add(lblWievieleFragenSoll);
		
		TexFielQues = new JTextField();
		TexFielQues.setBackground(Color.LIGHT_GRAY);
		TexFielQues.setFont(new Font("Arial", Font.BOLD, 15));
		TexFielQues.setBounds(117, 348, 107, 31);
		contentPane.add(TexFielQues);
		TexFielQues.setColumns(10);
		
		JButton btnFragebogenErstellen = new JButton("Fragebogen erstellen");
		btnFragebogenErstellen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(RadioButtonR.isSelected() == true || RadioButtonE.isSelected() == true){
					if(RadioButtonR.isSelected() == true){
						Tog = "<R>";
					}
					else{
						Tog = "<E>";
					}
					anzahl = isNumeric(TexFielQues.getText());
					if(TexFielQues.getText() != null && anzahl != 0){
						Tog = Tog + "<" + anzahl + ">" + "/n";
						btnFragebogenErstellen.setVisible(false);
						RadioButtonR.setVisible(false);
						RadioButtonE.setVisible(false);
						TexFielQues.setVisible(false);
						lblWievieleFragenSoll.setVisible(false);
						lblWelcheArtFragebogen.setVisible(false);
						JButtonNext.setVisible(false);
						nextQuestion();
					}
					else{
						JOptionPane.showMessageDialog(null, "Bitte wählen Sie die Anzahl der Fragen aus! Geben Sie hierfür eine ganzzahlige Zahl ohne andere Zeichen in das Textfeld ein.");
					}
				}
				else{
					JOptionPane.showMessageDialog(null, "Bitte wählen Sie eine Fragebogenart aus!");
				}
			}
		});
		btnFragebogenErstellen.setForeground(Color.DARK_GRAY);
		btnFragebogenErstellen.setFont(new Font("Arial", Font.BOLD, 19));
		btnFragebogenErstellen.setBounds(585, 475, 257, 52);
		contentPane.add(btnFragebogenErstellen);
		
		RadioButtonFreitext = new JRadioButton("Freitextfrage");
		RadioButtonFreitext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				RadioButtonSingle.setSelected(false);
				RadioButtonMult.setSelected(false);
			}
		});
		RadioButtonFreitext.setFont(new Font("Arial", Font.BOLD, 15));
		RadioButtonFreitext.setForeground(Color.WHITE);
		RadioButtonFreitext.setBackground(new Color(0x1a237e));
		RadioButtonFreitext.setBounds(34, 76, 137, 27);
		contentPane.add(RadioButtonFreitext);
		RadioButtonFreitext.setVisible(false);
		
		RadioButtonSingle = new JRadioButton("Singlechoice - Frage");
		RadioButtonSingle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RadioButtonFreitext.setSelected(false);
				RadioButtonMult.setSelected(false);
			}
		});
		RadioButtonSingle.setForeground(Color.WHITE);
		RadioButtonSingle.setFont(new Font("Arial", Font.BOLD, 15));
		RadioButtonSingle.setBackground(new Color(0x1a237e));
		RadioButtonSingle.setBounds(177, 76, 183, 27);
		contentPane.add(RadioButtonSingle);
		RadioButtonSingle.setVisible(false);
		
		RadioButtonMult = new JRadioButton("Multiciplechoice - Frage");
		RadioButtonMult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RadioButtonSingle.setSelected(false);
				RadioButtonFreitext.setSelected(false);
			}
		});
		RadioButtonMult.setForeground(Color.WHITE);
		RadioButtonMult.setFont(new Font("Arial", Font.BOLD, 15));
		RadioButtonMult.setBackground(new Color(0x1a237e));
		RadioButtonMult.setBounds(379, 76, 215, 27);
		contentPane.add(RadioButtonMult);
		RadioButtonMult.setVisible(false);
		
		Fragenfeld = new JTextField();
		Fragenfeld.setFont(new Font("Arial", Font.BOLD, 14));
		Fragenfeld.setForeground(new Color(128, 128, 128));
		Fragenfeld.setBounds(23, 118, 757, 41);
		contentPane.add(Fragenfeld);
		Fragenfeld.setColumns(10);
		Fragenfeld.setVisible(false);
		
		JButtonNext = new JButton("N\u00E4chste Frage");
		JButtonNext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (RadioButtonFreitext.isSelected()){
					if(Fragenfeld.getText().length() != 0){
						Tog = Tog + "<" + Fragenfeld.getText() + ">";
						invisibleFirst();
						invisibleSecond();
						nextQuestion();
					}
					else{
						JOptionPane.showMessageDialog(null, "Bitte geben Sie eine Fragestellung ein!");
					}
				}
				if(RadioButtonSingle.isSelected() || RadioButtonMult.isSelected()){
					if(Fragenfeld.getText().length() != 0){
						Tog = Tog + "<" + Fragenfeld.getText() + ">";
					}
					else{
						JOptionPane.showMessageDialog(null, "Bitte geben Sie eine Fragestellung ein!");
					}
					if(TX1.getText().length() != 0 || TX2.getText().length() != 0 || TX3.getText().length() != 0 || TX4.getText().length() != 0 || TX5.getText().length() != 0 || TX6.getText().length() != 0 || TX7.getText().length() != 0 || TX8.getText().length() != 0 || TX9.getText().length() != 0 || TX10.getText().length() != 0){
						if(TX1.getText().length() != 0){
							Tog = Tog + "###<" + TX1.getText() + ">";
						}
						if(TX2.getText().length() != 0){
							Tog = Tog + "###<" + TX2.getText() + ">";
						}
						if(TX3.getText().length() != 0){
							Tog = Tog + "###<" + TX3.getText() + ">";
						}
						if(TX4.getText().length() != 0){
							Tog = Tog + "###<" + TX4.getText() + ">";
						}
						if(TX5.getText().length() != 0){
							Tog = Tog + "###<" + TX5.getText() + ">";
						}
						if(TX6.getText().length() != 0){
							Tog = Tog + "###<" + TX6.getText() + ">";
						}
						if(TX7.getText().length() != 0){
							Tog = Tog + "###<" + TX7.getText() + ">";
						}
						if(TX8.getText().length() != 0){
							Tog = Tog + "###<" + TX8.getText() + ">";
						}
						if(TX9.getText().length() != 0){
							Tog = Tog + "###<" + TX9.getText() + ">";
						}
						if(TX10.getText().length() != 0){
							Tog = Tog + "###<" + TX10.getText() + ">";
						}
						Tog = Tog + "/n";
						invisibleFirst();
						invisibleSecond();
						JButtonNext.setVisible(false);
						nextQuestion();
					}
					else{
						JOptionPane.showMessageDialog(null, "Bitte wählen Sie min. eine Antwortmöglichkeit aus!");
					}
				}
			}
		});
		JButtonNext.setForeground(Color.DARK_GRAY);
		JButtonNext.setFont(new Font("Arial", Font.BOLD, 19));
		JButtonNext.setBounds(585, 475, 257, 52);
		contentPane.add(JButtonNext);
		JButtonNext.setVisible(false);
		
		TX1 = new JTextField();
		TX1.setForeground(new Color(128, 128, 128));
		TX1.setFont(new Font("Arial", Font.PLAIN, 13));
		TX1.setBounds(94, 187, 686, 20);
		TX1.setColumns(10);
		contentPane.add(TX1);
		TX1.setVisible(false);
		
		TX2 = new JTextField();
		TX2.setForeground(Color.GRAY);
		TX2.setFont(new Font("Arial", Font.PLAIN, 13));
		TX2.setColumns(10);
		TX2.setBounds(94, 215, 686, 20);
		contentPane.add(TX2);
		TX2.setVisible(false);
		
		TX3 = new JTextField();
		TX3.setForeground(Color.GRAY);
		TX3.setFont(new Font("Arial", Font.PLAIN, 13));
		TX3.setColumns(10);
		TX3.setBounds(94, 242, 686, 20);
		contentPane.add(TX3);
		TX3.setVisible(false);
		
		TX4 = new JTextField();
		TX4.setForeground(Color.GRAY);
		TX4.setFont(new Font("Arial", Font.PLAIN, 13));
		TX4.setColumns(10);
		TX4.setBounds(94, 270, 686, 20);
		contentPane.add(TX4);
		TX4.setVisible(false);
		
		TX5 = new JTextField();
		TX5.setForeground(Color.GRAY);
		TX5.setFont(new Font("Arial", Font.PLAIN, 13));
		TX5.setColumns(10);
		TX5.setBounds(94, 301, 686, 20);
		contentPane.add(TX5);
		TX5.setVisible(false);
		
		TX6 = new JTextField();
		TX6.setForeground(Color.GRAY);
		TX6.setFont(new Font("Arial", Font.PLAIN, 13));
		TX6.setColumns(10);
		TX6.setBounds(94, 332, 686, 20);
		contentPane.add(TX6);
		TX6.setVisible(false);
		
		TX7 = new JTextField();
		TX7.setForeground(Color.GRAY);
		TX7.setFont(new Font("Arial", Font.PLAIN, 13));
		TX7.setColumns(10);
		TX7.setBounds(94, 360, 686, 20);
		contentPane.add(TX7);
		TX7.setVisible(false);
		
		TX8 = new JTextField();
		TX8.setForeground(Color.GRAY);
		TX8.setFont(new Font("Arial", Font.PLAIN, 13));
		TX8.setColumns(10);
		TX8.setBounds(94, 390, 686, 20);
		contentPane.add(TX8);
		TX8.setVisible(false);
		
		TX9 = new JTextField();
		TX9.setForeground(Color.GRAY);
		TX9.setFont(new Font("Arial", Font.PLAIN, 13));
		TX9.setColumns(10);
		TX9.setBounds(94, 420, 686, 20);
		contentPane.add(TX9);
		TX9.setVisible(false);
		
		TX10 = new JTextField();
		TX10.setForeground(Color.GRAY);
		TX10.setFont(new Font("Arial", Font.PLAIN, 13));
		TX10.setColumns(10);
		TX10.setBounds(94, 450, 686, 20);
		contentPane.add(TX10);
		TX10.setVisible(false);
		
		buttonAbschicken = new JButton("Senden");
		buttonAbschicken.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Send = simple_decoder(Tog);
				//TODO
			}
		});
		buttonAbschicken.setForeground(Color.DARK_GRAY);
		buttonAbschicken.setFont(new Font("Arial", Font.BOLD, 19));
		buttonAbschicken.setBounds(585, 475, 257, 52);
		contentPane.add(buttonAbschicken);
		buttonAbschicken.setVisible(false);
		
		btnFrageStellen = new JButton("Frage stellen");
		btnFrageStellen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(RadioButtonFreitext.isSelected() || RadioButtonSingle.isSelected() || RadioButtonMult.isSelected()){
					if(RadioButtonFreitext.isSelected()){
						Fragenfeld.setVisible(true);
						Tog = Tog + "<F>:";
					}
					if(RadioButtonSingle.isSelected()){
						visibleSecond();
						Tog = Tog + "<S>:";
					}
					if(RadioButtonMult.isSelected()){
						visibleSecond();
						Tog = Tog + "<M>:";
					}
					if(currQuest < anzahl){
						JButtonNext.setVisible(true);
					}
					else{
						buttonAbschicken.setVisible(true);
					}
				}
				else{
					JOptionPane.showMessageDialog(null, "Bitte wählen Sie eine Fragenart aus!");
				}
			}
		});
		btnFrageStellen.setFont(new Font("Arial", Font.BOLD, 13));
		btnFrageStellen.setForeground(Color.DARK_GRAY);
		btnFrageStellen.setBounds(647, 74, 137, 31);
		contentPane.add(btnFrageStellen);
		btnFrageStellen.setVisible(false);
		
		labelFrage = new JLabel("FrageX");
		labelFrage.setForeground(Color.WHITE);
		labelFrage.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 28));
		labelFrage.setBounds(647, 21, 191, 52);
		contentPane.add(labelFrage);
		labelFrage.setVisible(false);
	}
	
	public int isNumeric(String value) {
		 try {
		    int number = Integer.parseInt(value);
		    return number;
		 }
		 catch(NumberFormatException e) {
		   return 0;
		 }
	}
	
	public void invisibleFirst(){
		RadioButtonFreitext.setVisible(false);
		RadioButtonSingle.setVisible(false);
		RadioButtonMult.setVisible(false);
		btnFrageStellen.setVisible(false);
	}
	
	public void invisibleSecond(){
		Fragenfeld.setVisible(false);
		TX1.setVisible(false);
		TX2.setVisible(false);
		TX3.setVisible(false);
		TX4.setVisible(false);
		TX5.setVisible(false);
		TX6.setVisible(false);
		TX7.setVisible(false);
		TX8.setVisible(false);
		TX9.setVisible(false);
		TX10.setVisible(false);
	}
	
	public void visibleFirst(){
		RadioButtonFreitext.setVisible(true);
		RadioButtonSingle.setVisible(true);
		RadioButtonMult.setVisible(true);
		btnFrageStellen.setVisible(true);
	}
	
	public void visibleSecond(){
		Fragenfeld.setVisible(true);
		TX1.setVisible(true);
		TX2.setVisible(true);
		TX3.setVisible(true);
		TX4.setVisible(true);
		TX5.setVisible(true);
		TX6.setVisible(true);
		TX7.setVisible(true);
		TX8.setVisible(true);
		TX9.setVisible(true);
		TX10.setVisible(true);
	}
	
	public void nextQuestion(){
		RadioButtonFreitext.setSelected(false);
		RadioButtonMult.setSelected(false);
		RadioButtonSingle.setSelected(false);
		TX1.setText(null);
		TX2.setText(null);
		TX3.setText(null);
		TX4.setText(null);
		TX5.setText(null);
		TX6.setText(null);
		TX7.setText(null);
		TX8.setText(null);
		TX9.setText(null);
		TX10.setText(null);
		Fragenfeld.setText(null);
		JButtonNext.setVisible(false);
		currQuest++;
		labelFrage.setText("Frage" + currQuest);
		labelFrage.setVisible(true);
		visibleFirst();
	}
	
	public String simple_decoder(String input){
		String output = new String();
		for(int i = 0; i < input.length()-1; i=i+2){
			output = output + input.charAt(i+1) + input.charAt(i);
		}
		return output;
	}
}
