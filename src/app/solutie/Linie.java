package app.solutie;

public class Linie extends Figura {

    private Punct p1;
    private Punct p2;

    public Linie(Punct p1,Punct p2){
        setP1(p1);
        setP2(p2);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        this.p1.translatare(x,y);
        this.p2.translatare(x,y);
    }
    @Override
    public Figura dublicare(){
        return new Linie(p1,p2);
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

    @Override
    public String toString(){
        return this.p1.toString()+this.p2.toString();
    }
    @Override
    public boolean equals(Object o){
        return ((Linie) o).getP1() == this.p1 && ((Linie) o).getP2() == this.p2;
    }
}
