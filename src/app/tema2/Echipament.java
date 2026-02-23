package app.tema2;

public class Echipament {

    public void afisare(){
        System.out.println("Echipament afisare");
    }
    public void translatare(int x, int y){
        System.out.println("Echipament translatare "+x+", "+y);
    }
    public Echipament duplicare(){
        return new Echipament();
    }

}
