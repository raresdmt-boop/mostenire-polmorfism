package app.solutie;

import java.util.ArrayList;
import java.util.List;

public class Desen extends Figura{

    List<Figura> figuri;
    public Desen(List<Figura> figuri){
       this.figuri=figuri;
    }
    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        for(Figura figura:figuri){
            figura.translatare(x,y);
        }
    }
    @Override
    public Figura dublicare(){
        return new Desen(figuri);
    }

    public List<Figura> getFiguri(){
        return figuri;
    }
    public void setFiguri(List<Figura> figuri){
        this.figuri=figuri;
    }

    @Override
    public String toString() {
        StringBuffer sb=new StringBuffer();
        int i=0;
        for(;i<figuri.size()-1;i++){
            sb.append(figuri.get(i).toString()+"\n");
        }
        sb.append(figuri.get(i).toString());
        return sb.toString();
    }
    @Override
    public boolean equals(Object o){
        for(Figura figura:figuri){
            if(!o.equals(figura)){
                return false;
            }
        }
        return true;
    }
}
