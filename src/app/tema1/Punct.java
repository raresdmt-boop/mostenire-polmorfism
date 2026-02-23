package app.tema1;


public class Punct extends Vehicul {

    private int x;
    private int y;

    public Punct(int x, int y){
        setX(x);
        setY(y);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        setX(this.getX() + x);
        setY(this.getY() + y);
    }
    @Override
    public Punct duplicare(){
        return new Punct(x,y);
    }

    @Override
    public String toString() {
        return "("+x+","+y+")";
    }
    @Override
    public boolean equals(Object obj) {
        return ((Punct)obj).getX() == this.getX() && ((Punct)obj).getY() == this.getY();
    }

    public int getX() {
        return x;
    }
    public void setX(int x) {
        validateCoord(x);
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        validateCoord(y);
        this.y = y;
    }

    private void validateCoord(int coord){
        if(coord<0){
            throw new IllegalArgumentException("Coord cannot be negative");
        }
    }
}
