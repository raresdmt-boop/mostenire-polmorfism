package app.incercare2;

public class Punct2 {

    private int coordX;
    private int coordY;

    public int getCoordX() {
        return coordX;
    }
    public void setCoordX(int coordX) {
        validateCoord(coordX);
        this.coordX = coordX;
    }
    public int getCoordY() {
        return coordY;
    }
    public void setCoordY(int coordY) {
        validateCoord(coordY);
        this.coordY = coordY;
    }

    public Punct2(int coordX, int coordY) {
        setCoordX(coordX);
        setCoordY(coordY);
    }

    @Override
    public String toString() {
        return "("+coordX+","+coordY+")";
    }

    public void movePunctUp(int x){
        this.setCoordX(getCoordX()+x);
    }

    public void movePunctDown(int x){
        this.setCoordX(getCoordX()-x);
        this.setCoordY(getCoordY()-x);
    }
    public void movePunctRight(int y){
        this.setCoordY(getCoordY()+y);
    }
    public void movePunctLeft(int y){
        this.setCoordY(getCoordY()-y);
    }
    public void move(int x, String direction){
        switch (direction){
            case "up":
                this.movePunctUp(x);
                break;
            case "down":
                this.movePunctDown(x);
                break;
            case "left":
                this.movePunctLeft(x);
                break;
            case "right":
                this.movePunctRight(x);
                break;
            default:
                System.out.println("Invalid direction");
                break;
        }
    }


    private void validateCoord(int coord) {
        if(coord<0){
            throw new IllegalArgumentException("coord cannot be negative");
        }
    }

}
