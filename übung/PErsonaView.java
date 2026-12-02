package übung;

import java.awt.*;

import javax.swing.*;

public class PErsonaView extends JFrame {
    //persona personaToShow; //nicht nötig
    //JPanel panelito; //nicht nötig wenn im kosntruktor bereits definiert wird
    
    public PErsonaView (persona personaToShow){
        super("fenster öffnet");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panelito = new PErsonaPanel(personaToShow);
        this.add(panelito);

        setSize(new Dimension(500, 500));
        setLocation(new Point(700, 300));
        setVisible(true);
    }

    public static void main(String[] args) {
        persona personaToShow = new persona("herr", "Dr.", "abc", "xyz");
        PErsonaView view = new PErsonaView(personaToShow);
        personaToShow.setNeuePErsonaView(view);
        new PErsonaControl(personaToShow);
    }
    

}
