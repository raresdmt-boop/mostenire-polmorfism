package app.tema1;

public class Bicicleta extends Automobil{

    public Bicicleta(Punct punct, String deplasare, int roti){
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
    public Bicicleta duplicare(){
        return new Bicicleta(this.getPunct(), this.getDeplasare(), this.getRoti());
    }

    @Override
    public String toString(){
        return super.toString();
    }
    @Override
    public boolean equals(Object o){
        return super.equals(o);
    }
}
