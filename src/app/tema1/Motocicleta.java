package app.tema1;

public class Motocicleta extends Automobil{

    public Motocicleta(Punct punct, String deplasare, int roti){
        super(punct, deplasare, roti);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        this.getPunct().translatare(x, y);
    }
    @Override
    public Motocicleta duplicare(){
        return new Motocicleta(this.getPunct(), this.getDeplasare(), this.getRoti());
    }

    @Override
    public String toString() {
        return super.toString();
    }
    @Override
    public boolean equals(Object o){
        return super.equals(o);
    }
}
