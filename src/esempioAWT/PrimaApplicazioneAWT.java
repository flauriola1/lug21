package esempioAWT;

import java.awt.*;

public class PrimaApplicazioneAWT {
	public static void main(String[] args)
	{
		Frame f = new Frame(); // creazione nuovo frame ( la finestra grafica)
		f.setTitle("Prima app AWT"); // scelta di un titolo
		f.setLayout(new FlowLayout());//scelta di un layout : FlowLayout affianca i contenuti uno accanto all'altro
		
		f.setLocation(100,100); // posizionamento finestra, riferendoci al suo angolo superiore sinistro
		
		f.add(new Button("Questo è in bottone 1"));
		f.add(new Button("Questo è il bottone 2"));
		
		//aggiunta campo testo
		
		f.add(new TextField("Questo è un campo di testo"));
		
		f.pack(); //adatta il frame ai contenuti ( non ho fissato le dimensioni)
		f.setVisible(true); // deve essere reso visibile
		
		
	}

}
