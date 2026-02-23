package app.exemplu6;

public class Angajat {

    private String nume;
    private int varsta;
    private double vechime;

    public Angajat(String nume, int varsta, double vechime) {
        setNume(nume);
        setVarsta(varsta);
        setVechime(vechime);
    }

    @Override
    public boolean equals(Object obj) {
        Angajat ang=(Angajat)obj;
        return ang.nume.equals(this.nume);
    }

    public Angajat(String line){
        String[] props = line.split(",");
        setNume(props[1]);
        setVarsta(Integer.parseInt(props[2]));
        setVechime(Double.parseDouble(props[3]));
    }

    @Override
    public String toString() {
        return this.nume+","+this.varsta+","+this.vechime;
    }

    public String getNume() {
        return nume;
    }
    public void setNume(String nume) {
        validateNume(nume);
        this.nume = nume;
    }
    public int getVarsta() {
        return varsta;
    }
    public void setVarsta(int varsta) {
        validateVarsta(varsta);
        this.varsta = varsta;
    }
    public double getVechime() {
        return vechime;
    }
    public void setVechime(double vechime) {
        validateVechime(vechime);
        this.vechime = vechime;
    }

    private void validateNume(String nume){
        if(nume.isBlank()){
            throw new IllegalArgumentException("Nume cannot be blank.");
        }
    }
    private void validateVarsta(int varsta){
        if(varsta<0){
            throw new IllegalArgumentException("Varsta cannot be negative.");
        }
    }
    private void validateVechime(double vechime){
        if(vechime<0){
            throw new IllegalArgumentException("Vechime cannot be negative.");
        }
    }

    public  void afisare(){
        System.out.println("Angajat afisare");
        System.out.println(this);
    }



}
