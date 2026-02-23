package app.exemplu5;

public class Fotoliu extends Mobilier{

    private String tapiterie;

    public Fotoliu(String denumire, double greutate, String material, String tapiterie) {
        super(denumire, greutate, material);
        setTapiterie(tapiterie);
    }
    public Fotoliu(String line){
        super(line);
        String[] props=line.split(",");
        setTapiterie(props[4]);
    }

    @Override
    public String toString() {
        return super.toString()+","+getTapiterie();
    }

    public String getTapiterie() {
        return tapiterie;
    }
    public void setTapiterie(String tapiterie) {
        validateTapiterie(tapiterie);
        this.tapiterie = tapiterie;
    }

    private void validateTapiterie(String tapiterie){
        if(tapiterie.isEmpty()){
            throw new IllegalArgumentException("Tapiterie cannot be blank");
        }
    }

    @Override
    public void afisare(){
        System.out.println("Fotoliu afisare");
        System.out.println(this);
    }
}
