package gestioneEventi;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout; //serve per evidenziare il JPanel nel JFrame

public class primaGestioneEventi {
	public static void main(String[] args)
	{
		
		JFrame f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("BorderLayout con Panel in Swing");
		f.setLayout(new BorderLayout());
		
		JPanel p = new JPanel (new GridLayout(2,2)); //JPanel creato con layout tramite il suo costruttore
		p.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
		JLabel lb = new JLabel("JLabel"); // JLabel, etichetta
		
		JComboBox<String> cb = new JComboBox<>();
		cb.addItem("Scrivi un saluto diurno in JTextArea");
		cb.addItem("Scrivi un saluto serale in JTextArea");
		cb.addItem("Cancella JTextArea");
		
		
		JTextArea ta = new JTextArea(5, 20);
		ta.append("JTextArea");
		
		JButton b1 = new JButton("Copia JTextField");
		JButton b2 = new JButton("Cancella JTextField");
		JTextField tf = new JTextField("JTextField");
		
		p.add(lb);
		p.add(cb);
		p.add(tf);
		f.add("North",b1);
		f.add("South",b2);
		f.add("East", ta);
		f.add("Center", p);
		
		f.setBounds(100,100, 700,150); 
		
		// ATTENZIONE! Impostando le dimensioni, non va chiamato pack perchè sovrascriverebbe adattandpo la finestra ai contenuti
		f.setVisible(true);
		
		

		// Gestione degli eventi//
		// b1: copia il testo da JTextField a JLabel
		
		b1.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(java.awt.event.ActionEvent e) 
			{
				String testoInserito = tf.getText(); // recupero del testo del JTextField
				lb.setText(testoInserito); // stampa del testo recuperato nella JLabel
			}
			
		});
		
		// b2 : cancella il testo nel JTextField
		
		b2.addActionListener(new java.awt.event.ActionListener() {
			@Override
			public void actionPerformed(java.awt.event.ActionEvent e)
			{
				tf.setText("");
				
				
			}});
			
		// JComboBox: scrivere messaggi pronti nella JTextArea(sostituendo il messaggio precedente)
			cb.addActionListener(new java.awt.event.ActionListener() {
				@Override
				public void actionPerformed(java.awt.event.ActionEvent e)
				{
					int indiceSelezionato = cb.getSelectedIndex();
					if(indiceSelezionato == 0)
					{
						ta.setText("Ti auguro una splendida giornata!\nNon stancarti troppo");
					}
					else if(indiceSelezionato == 1) {
						ta.setText("Buona Notte e buon riposo\nTe li meriti");
					}
					else if(indiceSelezionato == 2)
					{
						ta.setText("");
					}
				}
					
				});
		
		
		
	}
	
	
	

}
