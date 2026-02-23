package app.tema1;

public class Camion extends Automobil{

    private boolean remorca;

    public Camion(Punct punct, String deplasare, int roti, boolean remorca){
        super(punct,deplasare,roti);
        setRemorca(remorca);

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
    public Camion duplicare(){
        return new Camion(this.getPunct(), this.getDeplasare(), this.getRoti(), this.getRemorca());
    }

    public boolean getRemorca(){
        return remorca;
    }
    public void setRemorca(boolean remorca){
        this.remorca = remorca;
    }

    @Override
    public String toString(){
        return super.toString()+","+this.getRemorca();
    }
    @Override
    public boolean equals(Object o){
        return super.equals(o) && ((Camion)o).getRemorca()==remorca;
    }
}
