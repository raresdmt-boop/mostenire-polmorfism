package app.exemplu6;

public class Programator extends Angajat {

    private boolean backendProgrammer;

    public Programator(String nume, int varsta, double vechime, boolean backendProgrammer) {
        super(nume, varsta, vechime);
        setBackendProgrammer(backendProgrammer);
    }

    public Programator(String line) {
        super(line);
        String[] props = line.split(",");
        setBackendProgrammer(Boolean.parseBoolean(props[4]));
    }

    @Override
    public String toString() {
        return super.toString() + "," + this.backendProgrammer;
    }

    public boolean isBackendProgrammer() {
        return backendProgrammer;
    }

    public void setBackendProgrammer(boolean managerialClearance) {
        this.backendProgrammer = managerialClearance;
    }
    @Override
    public  void afisare(){
        System.out.println("Programator afisare");
        System.out.println(this);
    }

}
