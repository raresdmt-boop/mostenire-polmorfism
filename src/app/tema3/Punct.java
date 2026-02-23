package app.tema3;

public class Punct extends Instrument {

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
    public void translatare(int dx, int dy){
        setX(getX() + dx);
        setY(getY() + dy);
    }
    @Override
    public Punct duplicare(){
        return new Punct(getX(), getY());
    }

    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public String toString(){
        return "("+x+","+y+")";
    }
    @Override
    public boolean equals(Object o){
        return ((Punct)o).getX() == this.getX() && ((Punct)o).getY() == this.getY();
    }

}
