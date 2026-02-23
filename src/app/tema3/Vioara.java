package app.tema3;

public class Vioara extends Instrument{

    public Punct punct;
    private int coarde;
    private int arcus;

    public Vioara(Punct punct, int coarde, int arcus){
        setPunct(punct);
        setCoarde(coarde);
        setArcus(arcus);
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
    public Vioara duplicare(){
        return new Vioara(getPunct(),getCoarde(),getArcus());
    }

    public Punct getPunct() {
        return punct;
    }
    public void setPunct(Punct punct) {
        this.punct = punct;
    }
    public int getCoarde() {
        return coarde;
    }
    public void setCoarde(int coarde) {
        this.coarde = coarde;
    }
    public int getArcus() {
        return arcus;
    }
    public void setArcus(int arcus) {
        this.arcus = arcus;
    }

    @Override
    public String toString(){
        return getPunct().toString() + getCoarde() + getArcus();
    }
    @Override
    public boolean equals(Object o){
        return ((Vioara)o).getPunct().equals(this.punct) && ((Vioara)o).getCoarde()==this.getCoarde()
                && ((Vioara)o).getArcus()==this.getArcus();
    }
}
