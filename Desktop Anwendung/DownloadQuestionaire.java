import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JToggleButton;
import javax.swing.JTree;
import java.awt.Font;
import java.awt.List;

import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.AbstractListModel;
import javax.swing.JEditorPane;
import javax.swing.JScrollBar;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.event.AdjustmentListener;
import java.util.LinkedList;
import java.awt.event.AdjustmentEvent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextPane;
import javax.swing.JTextArea;
import javax.swing.JRadioButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.JScrollPane;

public class DownloadQuestionaire extends JFrame {

	private JPanel contentPane;
	public JLabel LabelWhich;
	public JLabel LabelAnzahl;
	public JLabel LabelZeit;
	public JLabel LabelApp;
	public JLabel LabelAktion;
	public JLabel LabelUsername;
	public JLabel LabelZWZeit;
	public JLabel LabelCurrQuest;
	public JLabel LabelFragestellung;
	public JRadioButton RB1;
	public JRadioButton RB2;
	public JRadioButton RB3;
	public JRadioButton RB4;
	public JRadioButton RB5;
	public JRadioButton RB6;
	public JRadioButton RB7;
	public JRadioButton RB8;
	public JRadioButton RB9;
	public JRadioButton RB10;
	public JEditorPane Textfeld;
	public String all;
	public char[] AllInOne;
	public String Anzahl;
	public String Zeit;
	public String App;
	public String Aktion;
	public String Username;
	public String ZWZeit;
	public JButton ButtonUpdate;
	public JButton ButtonNext;
	public int currQuest = 0;
	public int AnzahlFragen = 0;
	public int pos = 0;
	public JMenuItem FragebogenA;
	public JMenuItem FragebogenB;
	
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DownloadQuestionaire frame = new DownloadQuestionaire();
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
	public DownloadQuestionaire() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 588);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0x1a237e));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelTitle = new JLabel("Medeno");
		LabelTitle.setBounds(22, 11, 191, 52);
		LabelTitle.setForeground(Color.WHITE);
		LabelTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 28));
		contentPane.add(LabelTitle);
		
		LabelWhich = new JLabel("Art: Event");
		LabelWhich.setBounds(209, 85, 84, 28);
		LabelWhich.setFont(new Font("Arial", Font.BOLD, 15));
		LabelWhich.setForeground(Color.WHITE);
		contentPane.add(LabelWhich);
		LabelWhich.setVisible(false);
		
		LabelAnzahl = new JLabel("Anzahl der Fragen: 12");
		LabelAnzahl.setBounds(209, 136, 168, 28);
		LabelAnzahl.setForeground(Color.WHITE);
		LabelAnzahl.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(LabelAnzahl);
		LabelAnzahl.setVisible(false);
		
		LabelZeit = new JLabel("Zeit des Events: 12:16:34");
		LabelZeit.setBounds(209, 196, 191, 28);
		LabelZeit.setForeground(Color.WHITE);
		LabelZeit.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(LabelZeit);
		LabelZeit.setVisible(false);
		
		LabelApp = new JLabel("Appname: Facebook");
		LabelApp.setBounds(209, 254, 191, 28);
		LabelApp.setForeground(Color.WHITE);
		LabelApp.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(LabelApp);
		LabelApp.setVisible(false);
		
		LabelAktion = new JLabel("Aktion: L\u00F6schen");
		LabelAktion.setBounds(209, 315, 191, 28);
		LabelAktion.setForeground(Color.WHITE);
		LabelAktion.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(LabelAktion);
		LabelAktion.setVisible(false);
		
		LabelUsername = new JLabel("Username: TJFrankins");
		LabelUsername.setBounds(209, 372, 191, 28);
		LabelUsername.setForeground(Color.WHITE);
		LabelUsername.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(LabelUsername);
		LabelUsername.setVisible(false);
		
		LabelZWZeit = new JLabel("Vergangene Zeit: 23s");
		LabelZWZeit.setBounds(209, 434, 191, 28);
		LabelZWZeit.setForeground(Color.WHITE);
		LabelZWZeit.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(LabelZWZeit);
		LabelZWZeit.setVisible(false);
		
		LabelCurrQuest = new JLabel("Frage X");
		LabelCurrQuest.setBounds(663, 24, 191, 52);
		LabelCurrQuest.setForeground(Color.WHITE);
		LabelCurrQuest.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 28));
		contentPane.add(LabelCurrQuest);
		LabelCurrQuest.setVisible(false);
		
		LabelFragestellung = new JLabel("Wie hei\u00DFt der K\u00F6nig von England?");
		LabelFragestellung.setBounds(411, 85, 463, 52);
		LabelFragestellung.setForeground(Color.WHITE);
		LabelFragestellung.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 15));
		contentPane.add(LabelFragestellung);
		LabelFragestellung.setVisible(false);
		
		RB1 = new JRadioButton("");
		RB1.setBounds(411, 136, 443, 23);
		RB1.setEnabled(false);
		RB1.setForeground(Color.WHITE);
		RB1.setBackground(new Color (0x1a237e));
		RB1.setFont(new Font("Arial", Font.BOLD, 12));
		contentPane.add(RB1);
		RB1.setVisible(false);
		
		RB2 = new JRadioButton("");
		RB2.setBounds(411, 173, 443, 23);
		RB2.setEnabled(false);
		RB2.setForeground(Color.WHITE);
		RB2.setFont(new Font("Arial", Font.BOLD, 12));
		RB2.setBackground(new Color (0x1a237e));
		contentPane.add(RB2);
		RB2.setVisible(false);
		
		RB3 = new JRadioButton("");
		RB3.setBounds(411, 212, 443, 23);
		RB3.setEnabled(false);
		RB3.setForeground(Color.WHITE);
		RB3.setFont(new Font("Arial", Font.BOLD, 12));
		RB3.setBackground(new Color (0x1a237e));
		contentPane.add(RB3);
		RB3.setVisible(false);
		
		RB4 = new JRadioButton("");
		RB4.setBounds(411, 248, 443, 23);
		RB4.setEnabled(false);
		RB4.setForeground(Color.WHITE);
		RB4.setFont(new Font("Arial", Font.BOLD, 12));
		RB4.setBackground(new Color (0x1a237e));
		contentPane.add(RB4);
		RB4.setVisible(false);
		
		RB5 = new JRadioButton("");
		RB5.setBounds(411, 285, 443, 23);
		RB5.setEnabled(false);
		RB5.setForeground(Color.WHITE);
		RB5.setFont(new Font("Arial", Font.BOLD, 12));
		RB5.setBackground(new Color (0x1a237e));
		contentPane.add(RB5);
		RB5.setVisible(false);
		
		RB6 = new JRadioButton("");
		RB6.setBounds(411, 320, 443, 23);
		RB6.setEnabled(false);
		RB6.setForeground(Color.WHITE);
		RB6.setFont(new Font("Arial", Font.BOLD, 12));
		RB6.setBackground(new Color (0x1a237e));
		contentPane.add(RB6);
		RB6.setVisible(false);
		
		RB7 = new JRadioButton("");
		RB7.setBounds(411, 359, 443, 23);
		RB7.setEnabled(false);
		RB7.setForeground(Color.WHITE);
		RB7.setFont(new Font("Arial", Font.BOLD, 12));
		RB7.setBackground(new Color (0x1a237e));
		contentPane.add(RB7);
		RB7.setVisible(false);
		
		RB8 = new JRadioButton("");
		RB8.setBounds(411, 396, 443, 23);
		RB8.setForeground(Color.WHITE);
		RB8.setFont(new Font("Arial", Font.BOLD, 12));
		RB8.setBackground(new Color (0x1a237e));
		contentPane.add(RB8);
		RB8.setVisible(false);
		
		RB9 = new JRadioButton("");
		RB9.setBounds(411, 434, 443, 23);
		RB9.setEnabled(false);
		RB9.setForeground(Color.WHITE);
		RB9.setFont(new Font("Arial", Font.BOLD, 12));
		RB9.setBackground(new Color (0x1a237e));
		contentPane.add(RB9);
		RB9.setVisible(false);
		
		RB10 = new JRadioButton("");
		RB10.setBounds(411, 473, 443, 23);
		RB10.setEnabled(false);
		RB10.setForeground(Color.WHITE);
		RB10.setFont(new Font("Arial", Font.BOLD, 12));
		RB10.setBackground(new Color (0x1a237e));
		contentPane.add(RB10);
		RB10.setVisible(false);
		
		Textfeld = new JEditorPane();
		Textfeld.setBounds(411, 136, 443, 360);
		Textfeld.setForeground(Color.DARK_GRAY);
		Textfeld.setFont(new Font("Arial", Font.BOLD, 13));
		contentPane.add(Textfeld);
		Textfeld.setVisible(false);
		
		ButtonNext = new JButton("Vor");
		ButtonNext.setBounds(765, 503, 89, 23);
		ButtonNext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(currQuest + 1 == AnzahlFragen){
					ButtonNext.setVisible(false);
				}
				nextQuest();
			}
		});
		ButtonNext.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(ButtonNext);
		ButtonNext.setVisible(false);
		
		ButtonUpdate = new JButton("Update");
		ButtonUpdate.setBounds(209, 500, 119, 28);
		ButtonUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//TODO
			}
		});
		ButtonUpdate.setFont(new Font("Arial", Font.BOLD, 15));
		contentPane.add(ButtonUpdate);
		
		JTree Frageboegen = new JTree();
		Frageboegen.setBounds(10, 73, 179, 442);
		Frageboegen.setModel(new DefaultTreeModel(
			new DefaultMutableTreeNode("Frageb\u00F6gen") {
				{
					add(new DefaultMutableTreeNode("17.06.2016;14.07.13.txt"));
					add(new DefaultMutableTreeNode("23.06.2016;12.45.16.txt"));
					add(new DefaultMutableTreeNode("07.07.2016;03.03.03.txt"));
					add(new DefaultMutableTreeNode("11.07.2016;07.56.17.txt"));
				}
			}
		));
		Frageboegen.setFont(new Font("Arial", Font.PLAIN, 12));
		contentPane.add(Frageboegen);
		
	}
	
	public void nextQuest(){
		if(AllInOne[pos] == '<'){
			pos++;
			currQuest++;
			LabelCurrQuest.setVisible(true);
			LabelCurrQuest.setText("Frage: " + currQuest);
			if(AllInOne[pos] == 'F'){
				pos = pos + 3;
				Freitextfrage();
			}
			if(AllInOne[pos] == 'M' || AllInOne[pos] == 'S'){
				pos = pos + 3;
				Choice();
			}
		}
		else{
			JOptionPane.showMessageDialog(null, "Fehler");
		}
	}
	
	//Pos ist die Position nach dem Doppelpunkt
	public void Freitextfrage(){
		LabelFragestellung.setVisible(true);
		Textfeld.setVisible(true);
		String LineString = null;
		LineString = this.readLine(pos);
		char[] Line = LineString.toCharArray();
		int Klammern = 0;
		String Frage = null;
		String Antwort = null;
		for(int i = 0; Line[i] != '/' && (Line[i+1] != 'n' || Line[i+1] != '0'); i++){
			if(Line[i] == '<'){
				Klammern++;
				for(int j = 1; Line[i+j] != '>'; j++){
					if(Klammern == 1){
						Frage = Frage + Line[i+j];
					}
					if(Klammern == 2){
						Antwort = Antwort + Line[i+j];
					}
				}
			}
		}
		LabelFragestellung.setText(Frage);
		Textfeld.setText(Antwort);
		for(int i = 0; Line[i] != '/' && (Line[i+1] != 'n' || Line[i+1] != '0'); i++){
			pos++;
		}
		pos = pos + 2;
	}
	
	public void Choice(){
		LabelFragestellung.setVisible(true);
		String LineString = null;
		LineString = this.readLine(pos);
		char[] Line = LineString.toCharArray();
		String Frage = null;
		for(int i = 1; Line[i] != '>'; i++){
			Frage = Frage + Line[i];
		}
		int AnsPrint = 0;
		for(int i = 0; Line[i] != '/' && (Line[i + 1] != 'n' || Line[i + 1] != '0'); i++){
			if(Line[i] == '#' && Line[i + 1] == '#' && Line[i + 2] == '#'){
				AnsPrint++;
				i = i + 4;
				String Answerpossibility = null;
				for(int j = 1; Line[i] != '>'; j++){
					Answerpossibility = Answerpossibility + Line[i];
					i = i + j;
				}
				if(AnsPrint == 1){
					RB1.setVisible(true);
					RB1.setText(Answerpossibility);
				}if(AnsPrint == 2){
					RB2.setVisible(true);
					RB2.setText(Answerpossibility);
				}if(AnsPrint == 3){
					RB3.setVisible(true);
					RB3.setText(Answerpossibility);
				}if(AnsPrint == 4){
					RB4.setVisible(true);
					RB4.setText(Answerpossibility);
				}if(AnsPrint == 5){
					RB5.setVisible(true);
					RB5.setText(Answerpossibility);
				}if(AnsPrint == 6){
					RB6.setVisible(true);
					RB6.setText(Answerpossibility);
				}if(AnsPrint == 7){
					RB7.setVisible(true);
					RB7.setText(Answerpossibility);
				}if(AnsPrint == 8){
					RB8.setVisible(true);
					RB8.setText(Answerpossibility);
				}if(AnsPrint == 9){
					RB9.setVisible(true);
					RB9.setText(Answerpossibility);
				}
				if(AnsPrint == 10){
					RB10.setVisible(true);
					RB10.setText(Answerpossibility);
				}
			}
			if(Line[i] == '$' && Line[i + 1] == '$' && Line[i + 2] == '$'){
				i = i + 4;
				String Answer = null;
				for(int j = 1; Line[i] != '>'; j++){
					Answer = Answer + Line[i];
					i = i + j;
				}
				if(RB1.getText() == Answer){
					RB1.setSelected(true);
				}
				if(RB2.getText() == Answer){
					RB2.setSelected(true);
				}
				if(RB3.getText() == Answer){
					RB3.setSelected(true);
				}
				if(RB4.getText() == Answer){
					RB4.setSelected(true);
				}
				if(RB5.getText() == Answer){
					RB5.setSelected(true);
				}
				if(RB6.getText() == Answer){
					RB6.setSelected(true);
				}
				if(RB7.getText() == Answer){
					RB7.setSelected(true);
				}
				if(RB8.getText() == Answer){
					RB8.setSelected(true);
				}
				if(RB9.getText() == Answer){
					RB9.setSelected(true);
				}
				if(RB10.getText() == Answer){
					RB10.setSelected(true);
				}
			}
		}
		
		for(int i = 0; Line[i] != '/' && (Line[i+1] != 'n' || Line[i+1] != '0'); i++){
			pos++;
		}
		pos = pos + 2;
	}

	
	public String readLine(int pos){
		String Line = null;
		for(int i = 1; AllInOne[i+pos] != '/' && (AllInOne[i + pos + 1] != 'n' || AllInOne[i + pos + 1] != '0'); i++){
			Line = Line + AllInOne[i+pos];
		}
		return Line;
	}
	
	public void getMainSources(){
		int Klammern = 0;
		if(AllInOne[1] == 'E'){
			LabelWhich.setText("Art: Event");
		}
		else{
			LabelWhich.setText("Art: Frei");
		}
		for(int i = 0; AllInOne[i] != '/' && AllInOne[i+1] !=  'n'; i++){
			if(AllInOne[i] == '<'){
				Klammern++;
				if(Klammern == 2){
					Anzahl = null;
					for (int j = 1; AllInOne[i+j] != '>'; j++){
						Anzahl = Anzahl + AllInOne[i+j];
					}
				}
				
				if(Klammern == 3){
					Zeit = null;
					for (int j = 1; AllInOne[i+j] != '>'; j++){
						Zeit = Zeit + AllInOne[i+j];
					}
				}
				
				if(Klammern == 4){
					App = null;
					for (int j = 1; AllInOne[i+j] != '>'; j++){
						App = App + AllInOne[i+j];
					}
				}
				
				if(Klammern == 5){
					Aktion = null;
					for (int j = 1; AllInOne[i+j] != '>'; j++){
						Aktion = Aktion + AllInOne[i+j];
					}
				}
				
				if(Klammern == 6){
					Username = null;
					for (int j = 1; AllInOne[i+j] != '>'; j++){
						Username = Username + AllInOne[i+j];
					}
				}
				
				if(Klammern == 7){
					ZWZeit = null;
					for (int j = 1; AllInOne[i+j] != '>'; j++){
						ZWZeit = ZWZeit + AllInOne[i+j];
					}
				}
				pos++;
			}
			pos = pos + 3;
			LabelAnzahl.setText("Anzahl der Fragen: " + Anzahl);
			LabelZeit.setText("Zeit des Events: " + Zeit);
			LabelApp.setText("Appname: " + App);
			LabelAktion.setText("Aktion: " + Aktion);
			LabelUsername.setText("Username: " + Username);
			LabelZWZeit.setText("Vergangene Zeit: " + ZWZeit);
		}
	}
	
	public String simple_decoder(String input){
		String output = new String();
		for(int i = 0; i < input.length()-1; i=i+2){
			output = output + input.charAt(i+1) + input.charAt(i);
		}
		return output;
	}
	private static void addPopup(Component component, final JPopupMenu popup) {
	}
}
