package app.tema2;

public class Bicicleta extends Echipament {

    private Punct punct;
    private String cadru;
    private int roti;

    public Bicicleta(Punct punct, String cadru, int roti) {
        setPunct(punct);
        setCadru(cadru);
        setRoti(roti);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        punct.translatare(x,y);
    }
    @Override
    public Bicicleta duplicare(){
        return new Bicicleta(punct,cadru,roti);
    }

    public Punct getPunct() {
        return punct;
    }
    public void setPunct(Punct punct) {
        this.punct = punct;
    }
    public String getCadru() {
        return cadru;
    }
    public void setCadru(String cadru) {
        this.cadru = cadru;
    }
    public int getRoti() {
        return roti;
    }
    public void setRoti(int roti) {
        this.roti = roti;
    }

    @Override
    public String toString() {
        return getPunct()+", "+getCadru()+", "+getRoti();
    }
    @Override
    public boolean equals(Object o) {
        return ((Bicicleta) o).getPunct().equals(getPunct()) && ((Bicicleta) o).getCadru().equals(getCadru())
                && ((Bicicleta) o).getRoti()==getRoti();
    }

}
