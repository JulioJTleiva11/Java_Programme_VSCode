package Lab4;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class PersonCtrl extends JFrame implements ActionListener{
    //************Attribute************
    private Person personToShow;
    private JLabel anrede;  //zeile 1
    private JRadioButton herr, frau, keine;  //z2
    private JLabel titel, vorname, nachname; //z3
    private JComboBox<String> comboBoxTitel; //z4
    private static final String[] comboBoxTitels = {"Kein ", "Dr. ", "Prof. Dr. "}; //z4
    private JTextField vornameField, nachnameField; //z4
    private JLabel geborenAm; //z5
    private JComboBox<Integer> tag; //z6  Variante1 mit DefaultComboBoxModel<Integer>
    private DefaultComboBoxModel<Integer> tagModel;//z6 
    private JComboBox<Integer> monat;//z6  Variante2 mit Integer [] monate; hier deklariert
    private Integer [] monate; 
    //private JComboBox<Integer> jahr;//z6  Variante3 mit Integer [] jahre; im Konstruktor deklariert
    private JList<Integer> jahr;  //Variante3 mit JList und Integer [] jahre; im Konstruktor deklariert
    private JButton ok;    //z7


    public PersonCtrl(Person personToShow){
        super("Flowlayout Fenster zur Auswahl");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);//Fenstergröße nicht änderbar
        this.personToShow = personToShow;

        //************HauptContainerPanel************
        Container c = getContentPane();

        //************CenterPanel************new GridLayout(ZeileHorizontal_X, SpaltenVertikal_Y, Abst_X, Abst_Y));
        JPanel centerPanel = new JPanel(new GridLayout(7, 3, 5, 5));
        centerPanel.setBackground(Color.yellow);

        //zeile1 Anrede
        JPanel zeile1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        anrede = new JLabel("Anrede: ");

        //zeile2
        JPanel zeile2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        frau = new JRadioButton("Frau", true);
        herr = new JRadioButton("Herr");
        keine = new JRadioButton("Keine");

        ButtonGroup group = new ButtonGroup();
        group.add(frau);
        group.add(herr);
        group.add(keine);

        //zeile3
        JPanel zeile3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        titel = new JLabel("Titel: ");
        vorname = new JLabel("Vorname: ");
        nachname = new JLabel("Nachname: ");

        //zeile4
        JPanel zeile4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 20));
        comboBoxTitel = new JComboBox<String>(comboBoxTitels);
        vornameField =  new JTextField("Vorname eingeben",15);
        nachnameField = new JTextField("Nachname eingeben", 15);

        //zeile5
        JPanel zeile5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        geborenAm = new JLabel("Geboren am: ");

        //zeile6
        JPanel zeile6 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        tagModel = new DefaultComboBoxModel<>(); //z6  Variante1 mit DefaultComboBoxModel<Integer>
        for (int i = 0; i < 31; i++){
            tagModel.addElement(i + 1);
        }
        tag = new JComboBox<Integer>(tagModel);

        monate = new Integer[12];  // Integer [] monate = new Integer[12];  //z6  Variante2 mit Integer [] monate
        for ( int i = 0; i < 12; i++){
            monate[i] = i + 1;
        }
        monat = new JComboBox<Integer>(monate);
        
        // Integer[] jahre = new Integer[127];  //z3 Variante3 von 1900 bis 2026 sind 127integers
        // for (int i = 0; i < 127; i++){
        //     jahre[i] = i + 1900;
        // }
        // jahr = new JComboBox<Integer>(jahre);

        Integer[] jahre = new Integer[2026 - 1900 +1];  //Variante3 mit JList und Integer [] jahre;
        for (int i = 0; i < jahre.length; i++){
            jahre[i] = 1900 + i;
        }
        jahr =  new JList<Integer>(jahre);
        jahr.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jahr.setSelectedValue(1900, true);

        JScrollPane jahrScrollPane = new JScrollPane(jahr); //jahrScrollPane wird zum fenster added
        jahrScrollPane.setPreferredSize(new Dimension(100, 50));

        //zeile7
        JPanel zeile7 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        ok = new JButton("OK");
        ok.addActionListener(this);

        //************Add zu Fenster Container c************ Zeilen123... -> centerPanel -> Container c
        zeile1.add(anrede);
        centerPanel.add(zeile1);
        //c.add(centerPanel); //nur einmal siehe unten

        zeile2.add(herr);
        zeile2.add(frau);
        zeile2.add(keine);
        centerPanel.add(zeile2);

        zeile3.add(titel);
        zeile3.add(vorname);
        zeile3.add(nachname);
        centerPanel.add(zeile3);

        zeile4.add(comboBoxTitel);
        zeile4.add(vornameField);
        zeile4.add(nachnameField);
        centerPanel.add(zeile4);

        zeile5.add(geborenAm);
        centerPanel.add(zeile5);

        zeile6.add(tag);
        zeile6.add(monat);
        zeile6.add(jahrScrollPane);
        centerPanel.add(zeile6);

        zeile7.add(ok);
        centerPanel.add(zeile7);

        c.add(centerPanel); //nur einmal

        setLocation(new Point(30, 110));
        setSize(new Dimension(500, 600));//pack();//
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == ok){  //das ist der letzte Button zu drücken
            //JRadioButtons Konfiguration
            if(herr.isSelected()){
                personToShow.setAddress("Herr ");
            }
            else if(frau.isSelected()){
                personToShow.setAddress("Frau ");
            } 
            else if(keine.isSelected()){
                personToShow.setAddress(" ");
            } 

            //JComboBox Konfiguration
            Integer index = comboBoxTitel.getSelectedIndex();
            if(index == 0){
                personToShow.setTitle(" ");
            } else personToShow.setTitle(comboBoxTitels[index]);    

            //JTextField Konfiguration
            String eingabeVorname = vornameField.getText().trim();
            if(!eingabeVorname.isEmpty()){
                personToShow.setGivenName(eingabeVorname);
            }
            String eingabeNachname = nachnameField.getText().trim();
            if(!eingabeNachname.isEmpty()){
                personToShow.setSurname(eingabeNachname);
            }
        
        }


    }

}
