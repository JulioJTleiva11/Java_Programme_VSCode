package Lab4;

import java.time.*;

public class Person {
    //Attrib
    private String address; // Anrede
    private String title;   // "kein" "Dr. " "Prof. Dr. "
    private String givenName; //Vorname
    private String surname;   //Nachname
    private LocalDate birthday;
    PersonView myView;

    //Getter und setter
    public void setMyView(PersonView myView) {
        this.myView = myView;
    }
    public LocalDate getBirthday() {
        return birthday;
    }
    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
        if(myView != null){
            myView.repaint();
        }
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
        if(myView != null){
            myView.repaint();
        }
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
        if(myView != null){
            myView.repaint();
        }
    }
    public String getGivenName() {
        return givenName;
    }
    public void setGivenName(String givenName) {
        this.givenName = givenName;
        if(myView != null){
            myView.repaint();
        }
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
        if(myView != null){
            myView.repaint();
        }
    }

    //Konstruktoren
    public Person(String address, String title, String givenName, String surname) {
        this.address = address;
        this.title = title;
        this.givenName = givenName;
        this.surname = surname;
        this.myView = null;
    }
    public Person(String address, String title, String givenName, String surname, LocalDate birthday) {
        this.address = address;
        this.title = title;
        this.givenName = givenName;
        this.surname = surname;
        this.birthday = birthday;
        //this.myView = null;
    }
}
