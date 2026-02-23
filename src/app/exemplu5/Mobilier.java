package app.exemplu5;

public class Mobilier {

    private String denumire;
    private double greutate;
    private String material;

    public Mobilier(String denumire, double greutate, String material){
        setDenumire(denumire);
        setGreutate(greutate);
        setMaterial(material);
    }
    public Mobilier(String line){
        String[]props = line.split(",");
        setDenumire(props[1]);
        setGreutate(Double.parseDouble(props[2]));
        setMaterial(props[3]);
    }

    @Override
    public String toString(){
        return getDenumire() + "," + getGreutate() + "," + getMaterial();
    }
    @Override
    public boolean equals(Object o){
        Mobilier mobilier = (Mobilier) o;
        return mobilier.denumire.equals(this.denumire);
    }

    public String getDenumire() {
        return denumire;
    }
    public void setDenumire(String denumire) {
        validateDenumire(denumire);
        this.denumire = denumire;
    }
    public double getGreutate() {
        return greutate;
    }
    public void setGreutate(double greutate) {
        validateGreutate(greutate);
        this.greutate = greutate;
    }
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        validateMaterial(material);
        this.material = material;
    }

    private void validateDenumire(String denumire){
        if(denumire.isBlank()){
            throw new IllegalArgumentException("Denumire cannot be blank");
        }
    }
    private void validateGreutate(double greutate){
        if(greutate < 0){
            throw new IllegalArgumentException("Greutate cannot be negative");
        }
    }
    private void validateMaterial(String material){
        if(material == null || material.isBlank()){
            throw new IllegalArgumentException("Material cannot be blank");
        }
    }

    public void afisare(){
        System.out.println("Afisare");
        System.out.println(this);
    }

}
