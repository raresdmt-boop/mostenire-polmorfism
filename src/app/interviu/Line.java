package app.interviu;

import app.incercare2.Punct2;

public class Line {

    private  Punct punctA;
    private  Punct punctB;

    public Line(Punct punctA,Punct punctB) {
        this.punctA = punctA;
        this.punctB = punctB;
    }

    public void moveLineUp(int x){
        this.punctA.movePunctUp(x);
        this.punctB.movePunctUp(x);
    }

    @Override
    public String toString() {
        return this.punctA.toString()+this.punctB.toString();
    }

    public void moveLineDown(int x){
        this.getPunctA().movePunctDown(x);
        this.getPunctB().movePunctDown(x);

    }



    public Punct getPunctA() {
        return punctA;
    }

    public void setPunctA(Punct punctA) {
        this.punctA = punctA;
    }

    public Punct getPunctB() {
        return punctB;
    }

    public void setPunctB(Punct punctB) {
        this.punctB = punctB;
    }


}
