package app.exemplu1;

public class Avion extends Vehicul {

    private int aripi;
    private int roti;
    private boolean privateJet;

    public Avion(String model, String marca, int locuri, double motor, int greutate, int aripi, int roti, boolean privateJet){
        super(model,marca,locuri,motor,greutate);
        setAripi(aripi);
        setRoti(roti);
        setPrivateJet(privateJet);
    }

    public Avion(String line){
        super(line);
        String[] props = line.split(",");
        setAripi(Integer.parseInt(props[6]));
        setRoti(Integer.parseInt(props[7]));
        setPrivateJet(Boolean.parseBoolean(props[8]));
    }

    @Override
    public String toString(){
        return super.toString()+","+this.aripi+","+this.roti+","+this.privateJet;
    }

    public int getAripi() {
        return aripi;
    }
    public void setAripi(int aripi) {
        validateAripi(aripi);
        this.aripi = aripi;
    }
    public int getRoti() {
        return roti;
    }
    public void setRoti(int roti) {
        validateRoti(roti);
        this.roti = roti;
    }
    public boolean isPrivateJet() {
        return privateJet;
    }
    public void setPrivateJet(boolean privateJet) {
        this.privateJet = privateJet;
    }

    private void validateRoti(int roti){
        if(roti<0){
            throw new IllegalArgumentException("Roti cannot be negative");
        }
    }
    private void validateAripi(int aripi){
        if(aripi<0){
            throw new IllegalArgumentException("Aripi number invalid");
        }
    }

    public  void  eusuntAvion(){
        System.out.println("Avion");
    }
}
