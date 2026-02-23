package app.solutie;

public class Cerc extends Figura{

    private Punct p1;
    private Linie l1;

    public Cerc(Punct p1, Linie l1) {
        setP1(p1);
        setL1(l1);
    }

    @Override
    public void afisare(){
        System.out.println(this );
    }
    @Override
    public void translatare(int x, int y){
        this.p1.translatare(x,y);
        this.l1.translatare(x,y);
    }
    @Override
    public Figura dublicare(){
        return new Cerc(p1, l1);
    }

    public Punct getP1() {
        return p1;
    }
    public void setP1(Punct p1) {
        this.p1 = p1;
    }
    public Linie getL1() {
        return l1;
    }
    public void setL1(Linie l1) {
        this.l1 = l1;
    }

    @Override
    public String toString() {
        return "Cerc{" + "p1=" + p1.toString() + ", l1=" + l1.toString() + '}';
    }
    @Override
    public boolean equals(Object o) {
        return ((Cerc) o).p1.equals(this.p1) && ((Cerc) o).l1.equals(this.l1);
    }
}
