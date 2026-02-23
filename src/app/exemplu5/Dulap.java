package app.exemplu5;

public class Dulap extends Mobilier {

    public boolean usiGlisante;

    public Dulap(String denumire, double greutate, String material, boolean usiGlisante) {
        super(denumire, greutate, material);
        setUsiGlisante(usiGlisante);
    }
    public Dulap(String line){
        super(line);
        String [] props = line.split(",");
        setUsiGlisante(Boolean.parseBoolean(props[4]));
    }

    @Override
    public String toString(){
        return super.toString()+","+isUsiGlisante();
    }


    public boolean isUsiGlisante(){
        return usiGlisante;
    }
    public void setUsiGlisante(boolean usiGlisante){
        this.usiGlisante=usiGlisante;
    }

    @Override
    public void afisare(){
        System.out.println("Dulap afisare");
        System.out.println(this);
    }

}
