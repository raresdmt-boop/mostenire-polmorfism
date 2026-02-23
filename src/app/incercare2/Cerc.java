package app.incercare2;

import app.incercare2.Linie2;

public class Cerc extends Figura{

    private Linie2 raza;

    public Cerc(Punct2 p1, Linie2 raza) {
        Punct2 p2 = raza.getPunctB();
        super(p1,p2);
    }

    @Override
    public void moveUp(int x){
        super.moveUp(x);
        raza.moveUp(x);
    }

    @Override
    public String toString(){
        return super.toString();
    }
}
