package app.exemplu4;

public class CaracterJoc {

    private String nume;
    private int hp;
    private int nivel;

    public CaracterJoc(String nume, int hp, int nivel){
        setNume(nume);
        setHp(hp);
        setNivel(nivel);
    }
    public CaracterJoc(String line){
        String[] props=line.split(",");
        setNume(props[1]);
        setHp(Integer.parseInt(props[2]));
        setNivel(Integer.parseInt(props[3]));
    }

    @Override
    public String toString(){
        return this.getNume() + "," + this.getHp() + "," + this.getNivel();
    }
    @Override
    public boolean equals(Object o){
        CaracterJoc caracterJoc = (CaracterJoc) o;
        return caracterJoc.hp == this.hp;
    }

    public String getNume() {
        return nume;
    }
    public void setNume(String nume) {
        validateNume(nume);
        this.nume = nume;
    }
    public int getHp() {
        return hp;
    }
    public void setHp(int hp) {
        validateHP(hp);
        this.hp = hp;
    }
    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        validateNivel(nivel);
        this.nivel = nivel;
    }

    private void validateNume(String nume){
        if(nume.isBlank()){
            throw new IllegalArgumentException("Nume cannot be blank");
        }
    }
    private void validateHP(int hp){
        if(hp<0){
            throw new IllegalArgumentException("Starting HP cannot be less than 0");
        }
    }
    private void validateNivel(int nivel){
        if(nivel<0){
            throw new IllegalArgumentException("Starting Nivel cannot be less than 0");
        }
    }

    public void afisare(){
        System.out.println("Caracter Joc afisare");
        System.out.println(this);
    }
}
