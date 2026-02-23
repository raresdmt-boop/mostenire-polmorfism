package app.tema2;

public class Minge extends Echipament {

    private Punct punct;
    private String material;
    private double dimensiune;

    public Minge(Punct punct, String material, double dimensiune) {
        setPunct(punct);
        setMaterial(material);
        setDimensiune(dimensiune);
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
    public Minge duplicare(){
        return new Minge(punct,material,dimensiune);
    }

    public Punct getPunct() {
        return punct;
    }
    public void setPunct(Punct punct) {
        this.punct = punct;
    }
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public double getDimensiune() {
        return dimensiune;
    }
    public void setDimensiune(double dimensiune) {
        this.dimensiune = dimensiune;
    }

    @Override
    public String toString() {
        return getPunct()+", "+getMaterial()+", "+getDimensiune();
    }

    @Override
    public boolean equals(Object obj) {
        return ((Minge)obj).punct.equals(this.punct) && ((Minge)obj).getDimensiune()==this.dimensiune &&
                ((Minge)obj).getMaterial().equals(this.material);
    }

}
