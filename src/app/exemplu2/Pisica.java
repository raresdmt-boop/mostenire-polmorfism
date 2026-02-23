package app.exemplu2;

public class Pisica extends Animale{

    private String rasa;
    private boolean mustati;
    private int gheare;

    public Pisica (String specie, String nume, int picioare, double greutate, boolean coada, String rasa, boolean mustati, int gheare){
        super(specie, nume, picioare, greutate, coada);
        setRasa(rasa);
        setMustati(mustati);
        setGheare(gheare);
    }
    public Pisica (String line){
        super(line);
        String[] props = line.split(",");
        setRasa(props[6]);
        setMustati(Boolean.parseBoolean(props[7]));
        setGheare(Integer.parseInt(props[8]));
    }

    @Override
    public String toString(){
         return super.toString()+","+this.rasa+","+this.mustati+","+this.gheare;
    }

    public String getRasa() {
        return rasa;
    }
    public void setRasa(String rasa) {
        validateRasa(rasa);
        this.rasa = rasa;
    }
    public boolean isMustati() {
        return mustati;
    }
    public void setMustati(boolean mustati) {
        this.mustati = mustati;
    }
    public int getGheare() {
        return gheare;
    }
    public void setGheare(int gheare) {
        this.gheare = gheare;
    }

    public void validateRasa(String rasa){
        if(rasa.isEmpty()){
            throw new IllegalArgumentException("Rasa cannot be blank");
        }
    }
    public void validateGheare(String gheare){
        if(gheare.isEmpty()){
            throw new IllegalArgumentException("Gheare cannot be blank");
        }
    }
}
