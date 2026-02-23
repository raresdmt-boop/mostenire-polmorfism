package app.tema1;

public class Vehicul {

    public void afisare(){
         System.out.println("Vehicul afisare");
    }
    public void translatare(int x, int y){
        System.out.println("Translatare "+x+" "+y);
    }
    public Vehicul duplicare(){
        System.out.println("Vehicul duplicare");
        return new Vehicul();
    }
}
