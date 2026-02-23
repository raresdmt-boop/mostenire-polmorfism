package app.tema3;

public class Saxofon extends Pian{

    private String sunete;

    public Saxofon(Punct punct, int ance, int coarde, String sunete){
        super(punct, ance, coarde);
        setSunete(sunete);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        this.getPunct().translatare(x,y);
    }
    @Override
    public Saxofon duplicare(){
        return new Saxofon(getPunct(), getClape(), getCoarde(),  getSunete());
    }


    public String getSunete() {
        return sunete;
    }
    public void setSunete(String sunete) {
        this.sunete = sunete;
    }

    @Override
    public String toString() {
        return super.toString() + ", "+ getSunete();
    }
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && ((Saxofon) obj).getSunete().equals(getSunete());
    }
}
