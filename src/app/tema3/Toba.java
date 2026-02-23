package app.tema3;

public class Toba extends Instrument{

    private Punct punct;
    private String membrana;
    private String bete;

    public Toba(Punct punct, String membrana, String bete) {
        setPunct(punct);
        setMembrana(membrana);
        setBete(bete);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        getPunct().translatare(x,y);
    }
    @Override
    public Toba duplicare(){
        return new Toba(punct,membrana,bete);
    }

    public Punct getPunct() {
        return punct;
    }
    public void setPunct(Punct punct) {
        this.punct = punct;
    }
    public String getMembrana() {
        return membrana;
    }
    public void setMembrana(String membrana) {
        this.membrana = membrana;
    }
    public String getBete() {
        return bete;
    }
    public void setBete(String bete) {
        this.bete = bete;
    }

    @Override
    public String toString(){
        return getPunct()+", "+ getMembrana() + ", " + getBete();
    }
    @Override
    public boolean equals(Object o){
        return ((Toba)o).getMembrana().equals(this.membrana) && ((Toba)o).getBete().equals(this.bete);
    }
}
