package app.exemplu2;

public class Animale {

    private String specie;
    private String nume;
    private int picioare;
    private double greutate;
    private boolean coada;

    public Animale(String specie, String nume, int picioare, double greutate, boolean coada){
        setSpecie(specie);
        setNume(nume);
        setPicioare(picioare);
        setGreutate(greutate);
        setCoada(coada);
    }
    public Animale(String line){
        String[] props  = line.split(",");
        setSpecie(props[1]);
        setNume(props[2]);
        setPicioare(Integer.parseInt(props[3]));
        setGreutate(Double.parseDouble(props[4]));
        setCoada(Boolean.parseBoolean(props[5]));
    }

    @Override
    public String toString(){
        return this.specie+","+this.nume+","+this.picioare+","+this.greutate+","+this.coada;
    }


    public String getSpecie() {
        return specie;
    }
    public void setSpecie(String specie) {
        validateSpecie(specie);
        this.specie = specie;
    }
    public String getNume() {
        return nume;
    }
    public void setNume(String nume) {
        validateNume(nume);
        this.nume = nume;
    }
    public int getPicioare() {
        return picioare;
    }
    public void setPicioare(int picioare) {
        validatePicioare(picioare);
        this.picioare = picioare;
    }
    public double getGreutate() {
        return greutate;
    }
    public void setGreutate(double greutate) {
        validateGreutate(greutate);
        this.greutate = greutate;
    }
    public boolean isCoada() {
        return coada;
    }
    public void setCoada(boolean coada) {
        this.coada = coada;
    }


    private void validateSpecie(String specie){
        if(specie.isBlank()){
            throw new IllegalArgumentException("Specie cannot be blank");
        }
    }
    private void validateNume(String nume){
        if(nume.isBlank()){
            throw new IllegalArgumentException("Nume cannot be blank");
        }
    }
    private void validatePicioare(int picioare){
        if(picioare<0){
            throw new IllegalArgumentException("Picioare cannot be negative");
        }
    }
    private void validateGreutate(double greutate){
        if(greutate<0){
            throw new IllegalArgumentException("Greutate cannot be negative");
        }
    }

}
