package app.exemplu6;

public class Manager extends Angajat {

    private boolean upperManagement;

    public Manager(String nume, int varsta, double vechime, boolean upperManagement) {
        super(nume, varsta, vechime);
        setUpperManagement(upperManagement);
    }
    public Manager(String line){
        super(line);
        String [] props = line.split(",");
        setUpperManagement(Boolean.parseBoolean(props[4]));

    }

    @Override
    public String toString() {
        return super.toString() + "," + this.upperManagement;
    };

    public boolean isUpperManagement() {
        return upperManagement;
    }
    public void setUpperManagement(boolean upperManagement) {
        this.upperManagement = upperManagement;
    }
    @Override
    public  void afisare(){
        System.out.println("Manager afisare");
        System.out.println(this);
    }
}
