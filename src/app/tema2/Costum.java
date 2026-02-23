package app.tema2;

import java.util.ArrayList;
import java.util.List;

public class Costum extends Minge{

    private List<String> culori;
    private String numar;

    public Costum(Punct punct, String material, double dimensiune, List<String> culori, String numar){
        super(punct,material,dimensiune);
        setCulori(culori);
        setNumar(numar);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        getPunct().translatare(x,y);
    }
    @Override
    public Costum duplicare(){
        return new Costum( getPunct(), getMaterial(), getDimensiune(), getCulori(), getNumar());
    }

    public List<String> getCulori() {
        return culori;
    }
    public void setCulori(List<String> culori) {
        this.culori = culori;
    }
    public String getNumar() {
        return numar;
    }
    public void setNumar(String numar) {
        this.numar = numar;
    }

    @Override
    public String toString(){
        StringBuffer sb = new StringBuffer();
        for(String c : culori){
            sb.append(c).append(" ");
        }
        return super.toString() + " " + sb + getNumar();
    }
    @Override
    public boolean equals(Object o){
        return super.equals(o) && ((Costum)o).getCulori().equals(getCulori()) &&
                getNumar().equals(((Costum)o).getNumar());
    }
}
