package app.incercare2;

public class Figura {

    private Punct2 p1;
    private Punct2 p2;

    public Figura(Punct2 p1, Punct2 p2) {
        setP1(p1);
        setP2(p2);
    }

    public Punct2 getP1() {
        return p1;
    }
    public void setP1(Punct2 p1) {
        this.p1 = p1;
    }
    public Punct2 getP2() {
        return p2;
    }
    public void setP2(Punct2 p2) {
        this.p2 = p2;
    }

    public void moveUp(int x){
        p1.movePunctUp(x);
        p2.movePunctUp(x);
    }
    public void move(int x, String direction){
        switch (direction){
            case "up":
                p1.move(x, direction);
                p2.move(x, direction);
                break;
            case "down":
                p1.move(x, direction);
                p2.move(x, direction);
                break;
            case "left":
                p1.move(x, direction);
                p2.move(x, direction);
                break;
            case "right":
                p1.move(x, direction);
                p2.move(x, direction);
                break;
            default:
                System.out.println("Invalid direction");
                break;
        }
    }

    @Override
    public String toString() {
        return this.p1.toString()+this.p2.toString();
    }
}
