package übung;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class PErsonaControl extends  JFrame implements ActionListener{
    persona personaToShow;
    private JLabel anrede;
    private JRadioButton herr, frau, keiner;
    private JComboBox <String> comboboxTitel;
    private static final String[] titel = {" ", "Dr.", "Prof. Dr."};
    private JTextField vorname, nachname;
    private JButton ok;


    public PErsonaControl (persona personaToShow){
        //JFrame Grund-Attrib
        super("fenster zur Eintippen");
        this.personaToShow = personaToShow;  //sonst wird nichts auf dem anderen Fenster gezeigt beim JButton ok
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        //==================================================
        // HauptPanel Container c
        //==================================================
        Container c = getContentPane();

        //==================================================
        // centerPanel 
        //==================================================
        JPanel centerPanel = new JPanel(new GridLayout(7, 3, 5, 5));
        centerPanel.setBackground(Color.lightGray);

        //==================================================
        // Zeilen-Panel Attributte definieren: JLabel, JRadioButton, JButton, JtextField 
        //==================================================
        //zeile1: JPanel, JRadiobutton + ButtonGroup... 
        JPanel zeile1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        anrede = new JLabel("Anrede");
               
        // zeile2 
        JPanel zeile2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20)); 
        frau = new JRadioButton("Frau", true);
        herr =  new JRadioButton("Herr");
        keiner = new JRadioButton("keiner");

        ButtonGroup auswahl = new ButtonGroup();
        auswahl.add(frau);
        auswahl.add(herr);
        auswahl.add(keiner);

        //zeile3
        JPanel zeile3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        comboboxTitel = new JComboBox<>(titel);
        comboboxTitel.setPreferredSize(new Dimension(100, 50));
        comboboxTitel.setSelectedIndex(2);

        //zeile4
        JPanel zeile4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        vorname = new JTextField("Vorname eingeben ");
        nachname = new JTextField("Nachname eingeben ");

        //Zeile5
        JPanel zeile5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        ok = new JButton("OK-Button");
        ok.setToolTipText("Eingabe bestätigen!");
        comboboxTitel.setPreferredSize(new Dimension(100, 50));
        ok.addActionListener(this);

        //==================================================
        // add zu Fenster: zeile1.add(attribut) , centerPanel.add(zeile1) , Container c.add(centerPanel) 
        //==================================================
        zeile1.add(anrede);
        centerPanel.add(zeile1);
        c.add(centerPanel);

        zeile2.add(frau);
        zeile2.add(herr);
        zeile2.add(keiner);
        centerPanel.add(zeile2);
        c.add(centerPanel);

        zeile3.add(comboboxTitel);
        centerPanel.add(zeile3);
        c.add(centerPanel);

        zeile4.add(vorname);
        zeile4.add(nachname);
        centerPanel.add(zeile4);
        c.add(centerPanel);

        zeile5.add(ok);
        centerPanel.add(zeile5);
        c.add(centerPanel);

            //zeile1.add(Box.createHorizontalStrut(170));//Abstand zu anderen JRadioButton //Abstand zw. Attrib ************ 
            //ticket.setPreferredSize(new Dimension(200, 50));// Modifizieren der Grösse vom Button ************
            //ticket.setSelectedIndex(3); //selektiere was erscheint im JComboBox  ************ 
        
        //JFrame Grund-Attrib
        setSize(new Dimension(700, 800)); //this.pack();
        setLocation(new Point(10, 10));
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        //der letzte button entscheidet, also ganz oben if(e.getSource() == ok){...}
        if(e.getSource() == ok){ 
            //ziele2 Jradiobuttons adresse
            if(herr.isSelected()){
                personaToShow.setAdresse("Herr");
            }
            else if(frau.isSelected()){
                personaToShow.setAdresse("Frau");
            }
            else if(keiner.isSelected()){
                personaToShow.setAdresse(" ");
            }

            //zeile 3 titel JComboBox
            int indexSelect = comboboxTitel.getSelectedIndex(); //int für Indexspeicherung
            if(indexSelect == 0){
                personaToShow.setTitle(" ");
            }
            //else {personaToShow.setTitle(titel[indexSelect]);  } //elleganter die Darstellung
            else if(indexSelect == 1){
                personaToShow.setTitle("Dr. ");
            }
            else if(indexSelect == 2){
                personaToShow.setTitle("Prof. Dr. ");
            }

            //zeile 4 titel JComboBox
            String eingabe1 = vorname.getText().trim();
            if(!eingabe1.isEmpty()){
                personaToShow.setGivenNAme(eingabe1);
            }
            String eingabe2 = nachname.getText().trim();
            if(!eingabe2.isEmpty()){
                personaToShow.setSurname(eingabe2);
            }
        }
    }

}
