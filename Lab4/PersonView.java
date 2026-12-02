package Lab4;

import java.awt.*;

import javax.swing.*;

public class PersonView extends JFrame{
    //Attrib
    //Hier muss man ein neues JPanel erstellen für personToShow (und nicht "Person personToShow") deklarieren
    //JPanel panel = new JPanel();

    //Constructor
    public PersonView (Person personToShow){
        //JFrame Grund-Attrib
        super("PersonenDaten");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new PersonPanel(personToShow); //genau eine Komponente enthalten
        add(panel);  //die eine komponente zum Fenster adden

        setSize(new Dimension(700, 500));
        setLocation(new Point(590, 80));
        setVisible(true);

    }
    //Main
    public static void main(String[] args) {
        Person kloebner = new Person("Herr", "Dr.", "Anton", "Kloebner");
        PersonView neuesView = new PersonView(kloebner); //Kontrukstoraufruf, erzeugun des Views 
        kloebner.setMyView(neuesView); // hier wird das View neu gesetzt auf dem PersonObject
        new PersonCtrl(kloebner); // hier wird das View aktualisiert
    }
}
