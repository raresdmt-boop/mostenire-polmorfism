package app.solutie;



public class Dreptunghi extends Figura{

    private Punct p1;
    private Punct p2;
    private Punct p3;
    private Punct p4;

    public Dreptunghi(Punct p1, Punct p2){
        setP1(p1);
        setP2(p2);
        this.p3 = new Punct(p2.getX(), p1.getY());
        this.p4 = new Punct(p1.getX(), p2.getY());
    }


    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        this.p1.translatare(x,y);
        this.p2.translatare(x,y);
        this.p3.translatare(x,y);
        this.p4.translatare(x,y);
    }
    @Override
    public Figura dublicare(){
        return new Dreptunghi(p1,p2);
    }

    public Punct getP1() {
        return p1;
    }
    public void setP1(Punct p1) {
        this.p1 = p1;
    }
    public Punct getP2() {
        return p2;
    }
    public void setP2(Punct p2) {
        this.p2 = p2;
    }
    public Punct getP3() {
        return p3;
    }
    public void setP3(Punct p3) {
        this.p3 = p3;
    }
    public Punct getP4() {
        return p4;
    }
    public void setP4(Punct p4) {
        this.p4 = p4;
    }

    @Override
    public String toString() {
        return p1.toString() + " " + p2.toString() + " " + p3.toString() + " " + p4.toString();
    }
    @Override
    public boolean equals(Object obj) {
        return ((Dreptunghi)obj).getP1() == this.getP1() && ((Dreptunghi)obj).getP2() == this.getP2()
                && ((Dreptunghi)obj).getP3() == this.getP3()  && ((Dreptunghi)obj).getP4() == this.getP4();
    }

}
