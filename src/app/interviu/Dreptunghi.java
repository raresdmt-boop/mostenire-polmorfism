package app.interviu;

import java.util.ArrayList;
import java.util.List;

public class Dreptunghi {

    private Punct punctA;
    private Punct punctB;
    private Punct punctC;
    private Punct punctD;

    @Override
    public String toString() {
        return this.punctA+","+this.punctB+","+this.punctC+","+this.punctD;
    }

    public Dreptunghi(Punct punctA, Punct punctC){
        this.punctA = punctA;
        this.punctC = punctC;
        this.punctB = new Punct(punctC.getCoordX(), punctA.getCoordY());
        this.punctD = new Punct(punctA.getCoordX(), punctC.getCoordY());
    }

//    public Dreptunghi(Line AB, Line BC, Line CD, Line DA){
//        AB = new Line(punctA, punctB);
//        BC = new Line(punctB, punctC);
//        CD = new Line(punctC, punctD);
//        DA = new Line(punctD, punctA);
//
//    }

    public void moveFiguraUp(int x){
        this.getPunctA().movePunctUp(x);
        this.getPunctC().movePunctUp(x);
        this.getPunctD().movePunctUp(x);
        this.getPunctB().movePunctUp(x);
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
    public Punct getPunctC() {
        return punctC;
    }
    public void setPunctC(Punct punctC) {
        this.punctC = punctC;
    }
    public Punct getPunctD() {
        return punctD;
    }
    public void setPunctD(Punct punctD) {
        this.punctD = punctD;
    }

    public List<Line> createFigura(Punct punctA, Punct punctC){
        Dreptunghi dreptunghi =  new Dreptunghi(punctA, punctC);
        Line lineAB = new Line(dreptunghi.punctA, punctB);
        Line lineBC = new Line(dreptunghi.punctB, punctC);
        Line lineCD = new Line(dreptunghi.punctC, punctA);
        Line lineDA = new Line(dreptunghi.punctD, punctA);
        List<Line> dreptunghiLines = new ArrayList<Line>();
        dreptunghiLines.add(lineAB);
        dreptunghiLines.add(lineBC);
        dreptunghiLines.add(lineCD);
        dreptunghiLines.add(lineDA);
        return dreptunghiLines;
    }




}
