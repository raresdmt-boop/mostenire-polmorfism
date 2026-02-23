package app.tema3;

public class Chitara extends Instrument {

    private Punct punct;
    private int coarde;
    private String maner;

    public Chitara(Punct punct, int coarde, String maner) {
        setPunct(punct);
        setCoarde(coarde);
        setManer(maner);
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
    public Chitara duplicare(){
        return new Chitara(getPunct(),getCoarde(),getManer());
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
    public String getManer() {
        return maner;
    }
    public void setManer(String maner) {
        this.maner = maner;
    }

    @Override
    public String toString(){
        return getPunct()+", "+getCoarde()+", "+getManer();
    }
    @Override
    public boolean equals(Object o) {
        return ((Chitara) o).getPunct().equals(getPunct()) && ((Chitara) o).getCoarde()==getCoarde()
                && ((Chitara) o).getManer().equals(getManer());
    }
}
