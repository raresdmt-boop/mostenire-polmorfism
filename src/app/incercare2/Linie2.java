package app.incercare2;

public class Linie2 extends Figura {

    public Linie2(Punct2 A, Punct2 B) {
        super(A, B);
    }

    public Punct2 getPunctA() {
        return this.getP1();
    }
    public Punct2 getPunctB() {
        return this.getP2();
    }

    @Override
    public void move(int x, String direction){
        super.move(x, direction);
    }
    @Override
    public void moveUp(int x){
        super.moveUp(x);
    }
    @Override
    public String toString() {
        return super.toString();
    }
}
