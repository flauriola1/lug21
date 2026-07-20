package esempioSwing3;
import javax.swing.*;
import java.awt.GridLayout;

public class GridLayoutSwing {

	public static void main(String[] args) {
		JFrame f = new JFrame();
		f.setTitle("GridLayout Swing");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // programmazione della x per chiudere il frame
		f.setLayout(new GridLayout(3,2,10,20)); // scelta layout : 3 righe distanziate 10 pixel, 2 colonne distanziate 20 pixel
		
		// aggiunta componenti
		f.add(new JButton("Bottone 1")); // in 1,1
		f.add(new JLabel("")); // etichetta vuota come segnaposto in 1,2
		f.add(new JLabel("")); // etichetta vuota come segnaposto in 2,1
		f.add(new JButton("Bottone 2")); // 2,2 
		f.add(new JTextField("Campo di testo")); // in 3,1 
		f.add(new JTextField("Altro campo di testo")); // in 3,3
		
		f.pack();
		f.setVisible(true);
		
		
		
	}

}
