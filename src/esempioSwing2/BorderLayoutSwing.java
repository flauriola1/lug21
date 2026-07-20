package esempioSwing2;
import javax.swing.*;
import java.awt.BorderLayout;



public class BorderLayoutSwing {

	public static void main(String[] args) {
		
		JFrame f = new JFrame();
		f.setTitle("BorderLayout Swing");
		f.setLayout(new BorderLayout()); // scelta layout 
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // programmazione della x per chiudere il frame
		f.setLocation(100,100);
		
		// aggiunta contenuti del frame
		f.add(new JButton("Questo è il bottone 1"), BorderLayout.NORTH);
		f.add(new JButton("Questo è il bottone 2"), BorderLayout.CENTER);
		f.add(new JTextField("Questo è un campo di testo"), BorderLayout.SOUTH);
		
		f.pack();
		f.setVisible(true);
		
		
		
	}

}
