package app.tema1;

public class Autobuz extends Automobil{

    private int locuri;
    private String ruta;

    public Autobuz(Punct punct, String deplasare, int roti, int locuri, String ruta){
        super(punct, deplasare, roti);
        setLocuri(locuri);
        setRuta(ruta);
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
    public Autobuz duplicare(){
        return new Autobuz(this.getPunct(), this.getDeplasare(), this.getRoti(), this.getLocuri(), getRuta());
    }

    public int getLocuri() {
        return locuri;
    }
    public void setLocuri(int locuri) {
        this.locuri = locuri;
    }
    public String getRuta() {
        return ruta;
    }
    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    @Override
    public String toString(){
        return super.toString()+","+this.locuri+","+this.ruta;
    }
    @Override
    public boolean equals(Object o){
        return super.equals(o) && ((Autobuz)o).getRuta().equals(this.getRuta())
                && ((Autobuz)o).getLocuri() == this.getLocuri();
    }
}
