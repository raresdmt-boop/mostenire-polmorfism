package app.exemplu4;

public class Arcas extends CaracterJoc {

    private int precizie;

    public Arcas(String nume, int hp, int nivel, int precizie){
        super(nume, hp, nivel);
        setPrecizie(precizie);
    }
    public Arcas(String line){
        super(line);
        String [] props = line.split(",");
        setPrecizie(Integer.parseInt(props[4]));
    }

    @Override
    public String toString(){
        return super.toString()+","+getPrecizie();
    }

    public int getPrecizie() {
        return precizie;
    }
    public void setPrecizie(int precizie) {
        validatePrecizie(precizie);
        this.precizie = precizie;
    }

    private void validatePrecizie(int precizie){
        if(precizie < 0){
            throw new IllegalArgumentException("Precizie nu poate fi negativa");
        }
    }

    @Override
    public void afisare(){
        System.out.println("Arcas afisare");
        System.out.println(this);
    }

}
