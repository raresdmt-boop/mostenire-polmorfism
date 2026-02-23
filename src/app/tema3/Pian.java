package app.tema3;

public class Pian extends Instrument{

    private Punct punct;
    private int clape;
    private int coarde;

    public Pian(Punct punct, int clape, int coarde){
        setPunct(punct);
        setClape(clape);
        setCoarde(coarde);
    }

    @Override
    public void afisare(){
        System.out.println(this.getPunct());
    }
    @Override
    public void translatare(int x, int y){
        getPunct().translatare(x,y);
    }
    @Override
    public Pian duplicare(){
        return new Pian(getPunct(),getClape(),getCoarde());
    }

    public Punct getPunct() {
        return punct;
    }
    public void setPunct(Punct punct) {
        this.punct = punct;
    }
    public int getClape() {
        return clape;
    }
    public void setClape(int clape) {
        this.clape = clape;
    }
    public int getCoarde() {
        return coarde;
    }
    public void setCoarde(int coarde) {
        this.coarde = coarde;
    }

    @Override
    public String toString(){
        return getPunct().toString() + " " + getClape() + " " + getCoarde();
    }
    @Override
    public boolean equals(Object o){
        return ((Pian)o).getPunct().equals(this.getPunct()) && ((Pian)o).getClape() == this.getClape()
                && ((Pian)o).getCoarde() == this.getCoarde();
    }
}
