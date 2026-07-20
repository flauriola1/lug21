package esempioPanel;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout; //serve per evidenziare il JPanel nel JFrame


public class BorderLayoutPanelSwing {

	public static void main(String[] args) {
		
		JFrame f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("BorderLayout con Panel in Swing");
		f.setLayout(new BorderLayout());
		
		JPanel p = new JPanel (new GridLayout(2,2)); //JPanel creato con layout tramite il suo costruttore
		p.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
		JLabel lb = new JLabel("JLabel"); // JLabel, etichetta
		
		//menù a tendina ( in AWT corrisponde al Choice)
		JComboBox<String> cb = new JComboBox<>();
		cb.addItem("Scelta A");
		cb.addItem("Scelta B");
		cb.addItem("Scelta C");
		
		
		JTextArea ta = new JTextArea(5,20); // area di testo da 5 righe e 20 colonne
		ta.append("JTextArea"); // inserimento di contenuto nella JTextArea
		
		JButton b1 = new JButton("Bottone 1");
		JButton b2 = new JButton("Bottone 2");
		
		
		JTextField tf = new JTextField("JTextField"); // casella di testo
		
		//aggiunta di elementi al JPanel e del JPanel al JFrame
		
		p.add(lb);
		p.add(cb);
		p.add(tf);
		f.add("North", b1); // aggiunta di b1 nella casella NORTH del BorderLayout
		f.add("South", b2); 
		f.add("East", ta);
		f.add("Center", p); // aggiunta del JPanel nel JFrame con tutti i suoi contenuti
		
		f.setLocation(100,100);
		f.pack();
		f.setVisible(true);
		
		
		
	}

}
