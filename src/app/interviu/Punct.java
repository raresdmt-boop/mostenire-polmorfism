package app.interviu;

public class Punct {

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

    public Punct(int coordX, int coordY) {
        setCoordX(coordX);
        setCoordY(coordY);
    }

    private void validateCoord(int coord) {
        if(coord<0){
            throw new IllegalArgumentException("coord cannot be negative");
        }
    }

}
