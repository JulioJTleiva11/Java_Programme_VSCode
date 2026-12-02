package übung;

public class persona {
    //
    private String adresse;
    private String title;
    private String givenNAme;
    private String surname;
    
    private PErsonaView neuePErsonaView;
    
    public void setNeuePErsonaView(PErsonaView neuePErsonaView) {
        this.neuePErsonaView = neuePErsonaView;
    }
    //
    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
        if(neuePErsonaView != null){
            neuePErsonaView.repaint();
        }
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
        if(neuePErsonaView != null){
            neuePErsonaView.repaint();
        }
    }
    public String getGivenNAme() {
        return givenNAme;
    }
    public void setGivenNAme(String givenNAme) {
        this.givenNAme = givenNAme;
        if(neuePErsonaView != null){
            neuePErsonaView.repaint();
        }
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
        if(neuePErsonaView != null){
            neuePErsonaView.repaint();
        }
    }

    //
   
    public persona(String adresse, String title, String givenNAme, String surname) {
        this.adresse = adresse;
        this.title = title;
        this.givenNAme = givenNAme;
        this.surname = surname;
        this.neuePErsonaView = null;
    }

    

    


}
