package app.incercare2;

import app.interviu.Punct;

public class Dreptunghi2 extends Figura {

    private Punct2 p3;
    private Punct2 p4;

    public Dreptunghi2 (Punct2 A, Punct2 C) {
        super(A, C);
        this.p3 = new Punct2(C.getCoordX(), A.getCoordY());
        this.p4 = new Punct2(A.getCoordX(), C.getCoordY());
    }

    @Override
    public void move(int x, String direction) {
        super.move(x, direction);
        p3.move(x, direction);
        p4.move(x, direction);
    }
    @Override
    public void moveUp(int x){
        super.moveUp(x);
        p3.movePunctUp(x);
        p4.movePunctUp(x);
    }

    @Override
    public String toString(){
        return super.toString()+p3.toString()+p4.toString();
    }
}
