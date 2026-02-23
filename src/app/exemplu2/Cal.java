package app.exemplu2;

public class Cal extends Animale{

    private String rasa;
    private int dinti;

    public Cal(String specie, String nume, int picioare, double greutate, boolean coada, String rasa, int dinti){
        super(specie, nume, picioare, greutate, coada);
        setRasa(rasa);
        setDinti(dinti);
    }
    public Cal(String line){
        super(line);
        String [] props = line.split(",");
        setRasa(props[6]);
        setDinti(Integer.parseInt(props[7]));
    }

    @Override
    public String toString(){
        return super.toString()+","+this.rasa+","+this.dinti;
    }

    public String getRasa() {
        return rasa;
    }
    public void setRasa(String rasa) {
        validateRasa(rasa);
        this.rasa = rasa;
    }
    public int getDinti() {
        return dinti;
    }
    public void setDinti(int dinti) {
        validateDinti(dinti);
        this.dinti = dinti;
    }


    private void validateRasa(String rasa){
        if(rasa.isBlank()){
            throw new IllegalArgumentException("Rasa cannot be blank");
        }
    }
    private void validateDinti(int dinti){
        if(dinti<0){
            throw new IllegalArgumentException("Dinti cannot be negative");
        }
    }
}
