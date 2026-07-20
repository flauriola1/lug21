package esempioSwing1;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.TextField;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class PrimaApplicazioneSwing {

	public static void main(String[] args) {
		JFrame f = new JFrame(); // Frame di AWT diventa JFrame in Swing
		f.setTitle("Prima app Swing"); // titolo
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // programmazione della x per chiudere il frame
		f.setLayout(new FlowLayout()); // layout invariato, governato da AWT 
		f.setLocation(100, 100);
		
		f.add(new JButton("Questo è in bottone 1"));
		f.add(new JButton("Questo è il bottone 2"));
		
		//aggiunta campo testo
		
		f.add(new JTextField("Questo è un campo di testo"));
		
		f.pack(); //adatta il frame ai contenuti ( non ho fissato le dimensioni)
		f.setVisible(true); // deve essere reso visibile
		
		
		
		
		
	}

}
