package übung;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.*;

public class PErsonaPanel extends JPanel{
    persona personaToShow;

    public PErsonaPanel(persona personaToShow){
        setPreferredSize(new Dimension(400, 400));
        setBackground(Color.BLUE);
        this.personaToShow = personaToShow;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(personaToShow != null){
            g.setColor(Color.MAGENTA);
            g.setFont(new Font("Fontana", Font.BOLD, 25));
            g.drawString(personaToShow.getAdresse() + " " +
                        personaToShow.getTitle() + " " +
                        personaToShow.getGivenNAme() + " " +
                        personaToShow.getSurname() + " ", 
                        getWidth()/4, 
                        getHeight()/2);

        }
    }
    

}
