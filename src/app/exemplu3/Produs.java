package app.exemplu3;

public class Produs {

    private String nume;
    private double pret;
    private int stoc;

    public Produs(String nume, double pret, int stoc) {
        setNume(nume);
        setPret(pret);
        setStoc(stoc);
    }
    public Produs(String line){
        String [] props = line.split(",");
        setNume(props[1]);
        setPret(Double.parseDouble(props[2]));
        setStoc(Integer.parseInt(props[3]));
    }

    @Override
    public String toString(){
        return this.getNume() + "," + this.getPret() + "," + this.getStoc();
    }

    public String getNume(){
        return nume;
    }
    public void setNume(String nume){
        validateNume(nume);
        this.nume = nume;
    }
    public double getPret(){
        return pret;
    }
    public void setPret(double pret){
        validatePret(pret);
        this.pret = pret;
    }
    public int getStoc(){
        return stoc;
    }
    public void setStoc(int stoc){
        validateStoc(stoc);
        this.stoc = stoc;
    }

    private void validateNume(String nume){
        if(nume == null){
            throw new NullPointerException("nume is null");
        }
    }
    private void validatePret(double pret){
        if(pret < 0){
            throw new IllegalArgumentException("pret is negative");
        }
    }
    private void validateStoc(int stoc){
        if(stoc < 0){
            throw new IllegalArgumentException("stoc is negative");
        }
    }
}
