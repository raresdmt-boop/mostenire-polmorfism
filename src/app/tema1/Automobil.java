package app.tema1;

public class Automobil extends Vehicul{

    private Punct punct;
    private String deplasare;
    private int roti;

    public Automobil(Punct punct, String deplasare, int roti){
        setPunct(punct);
        setDeplasare(deplasare);
        setRoti(roti);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        punct.translatare(x,y);
    }
    @Override
    public Automobil duplicare(){
        return new Automobil(punct,deplasare,roti);
    }

    public String getDeplasare(){
        return deplasare;
    }
    public void setDeplasare(String deplasare){
        this.deplasare = deplasare;
    }
    public Punct getPunct(){
        return punct;
    }
    public void setPunct(Punct punct){
        this.punct = punct;
    }
    public int getRoti(){
        return roti;
    }
    public void setRoti(int roti){
        this.roti = roti;
    }


    @Override
    public String toString(){
        return punct.toString() + "," + deplasare+ "," + roti;
    }

    @Override
    public boolean equals(Object o){
        return ((Automobil)o).deplasare.equals(deplasare) && ((Automobil)o).punct.equals(punct)
                && ((Automobil)o).roti == roti;
    }

}
