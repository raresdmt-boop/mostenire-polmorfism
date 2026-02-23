package app.solutie;

public class Punct extends Figura{

    private int x;
    private int y;


    public Punct(int x, int y){
        this.x = x;
        this.y = y;
    }
    @Override
    public void afisare(){
        System.out.printf(this.toString());
    }
    @Override
    public void translatare(int x, int y){
        this.x+=x;
        this.y+=y;
    }
    @Override
    public Figura dublicare(){
        return new Punct(x,y);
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

    //suprascriem to String si Equals

    @Override
    public String toString(){
        return "("+this.x+","+this.y+")";
    }
    @Override
    public boolean equals(Object o){
       return ((Punct) o).getX() == this.x && ((Punct) o).getY() == this.y;
    }
}
