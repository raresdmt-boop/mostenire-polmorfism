package app.interviu;

import java.util.List;

public class Eticheta extends Dreptunghi{

    public String text;

    public Eticheta(Punct punctA, Punct punctC, String text){
        super(punctA, punctC);
        this.text = text;
    }

    @Override
    public String toString(){
        return super.toString()+this.text;
    }


    public void moveFiguraUp(int x){
        super.moveFiguraUp(x);
    }


}
