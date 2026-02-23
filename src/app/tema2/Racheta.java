package app.tema2;

public class Racheta extends Echipament {

    private Punct punct;
    private boolean maner;
    private String material;

    public Racheta(Punct punct, boolean maner, String material) {
        setPunct(punct);
        setManer(maner);
        setMaterial(material);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        this.punct.translatare(x,y);
    }
    @Override
    public Racheta duplicare(){
        return new Racheta(punct,maner,material);
    }

    public Punct getPunct(){
        return punct;
    }
    public void setPunct(Punct punct){
        this.punct = punct;
    }
    public String getManer() {
        return "Maner:" +maner;
    }
    public void setManer(boolean maner) {
        this.maner = maner;
    }
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return getPunct()+", "+getManer()+", "+getMaterial();
    }
    @Override
    public boolean equals(Object obj) {
        return ((Racheta)obj).getPunct().equals(getPunct()) && ((Racheta)obj).getManer().equals(getManer())
                && ((Racheta)obj).getMaterial().equals(getMaterial());
    }

}
