package app.exemplu1;
//todo
public class Masina extends Vehicul{

    private int roti;
    private boolean schimbatorDeViteze;

    public Masina(String model, String marca, int locuri, double motor, int greutate,int roti, boolean schimbatorDeViteze) {
        super(model,marca,locuri,motor,greutate);
        this.roti = roti;
        this.schimbatorDeViteze = schimbatorDeViteze;
    }

    public Masina(String line){
        super(line);
        String[] props = line.split(",");
        setRoti(Integer.parseInt(props[6]));
        setSchimbatorDeViteze(Boolean.parseBoolean(props[7]));
    }
    @Override
    public String toString() {
        return super.toString() +","+this.roti+","+this.schimbatorDeViteze;
    }

    public int getRoti() {
        return roti;
    }
    public void setRoti(int roti) {
        validateRoti(roti);
        this.roti = roti;
    }
    public boolean isSchimbatorDeViteze() {
        return schimbatorDeViteze;
    }
    public void setSchimbatorDeViteze(boolean schimbatorDeViteze) {
        this.schimbatorDeViteze = schimbatorDeViteze;
    }

    private void validateRoti(int roti) {
        if (roti < 0 || roti > 100)
            throw new IllegalArgumentException("Numarul de roti este invalid");
    }

    public void  euSuntMasina(){
        System.out.println("Masina");
    }

}
