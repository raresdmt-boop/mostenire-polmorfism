package app.interviu;

import java.util.ArrayList;
import java.util.List;

public class Cerc {

    public Punct punct;
    public int raza;
    public Punct punctulrazei;

    public Cerc(Punct punct, int raza){
        this.punct = punct;
        this.raza = raza;
        this.punctulrazei = new Punct(punct.getCoordX(), punct.getCoordY()+raza);
    }

    public double aria(){
        return raza*raza*3.14;
    }

    public List<Punct> createFigura(Punct punct, int raza){
        Cerc cerc = new Cerc(punct, raza);
        List<Punct> figura = new ArrayList<>();
        figura.add(punct);
        figura.add(cerc.punctulrazei);
        return figura;
    }

    public void moveFiguraUp(int x){
        this.punct.movePunctUp(x);
        this.punctulrazei.movePunctUp(x);
    }

}
