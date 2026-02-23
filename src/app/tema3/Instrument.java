package app.tema3;

public class Instrument {

    public void afisare(){
        System.out.println("Instrument afisare");
    }
    public void translatare(int x, int y){
        System.out.println("Instrument translatare");
    }
    public Instrument duplicare(){
        System.out.println("Instrument duplicare");
        return new Instrument();
    }

}
