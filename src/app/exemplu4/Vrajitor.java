package app.exemplu4;

public class Vrajitor extends CaracterJoc{

    private int putereMagica;

    public Vrajitor(String nume, int hp, int nivel, int putereMagica){
        super(nume, hp, nivel);
        setPutereMagica(putereMagica);
    }
    public Vrajitor(String line){
        super(line);
        String[] props = line.split(",");
        setPutereMagica(Integer.parseInt(props[4]));
    }

    @Override
    public String toString(){
        return super.toString()+","+getPutereMagica();
    }

    public int getPutereMagica() {
        return putereMagica;
    }
    public void setPutereMagica(int putereMagica) {
        validatePutereMagica(putereMagica);
        this.putereMagica = putereMagica;
    }

    private void validatePutereMagica(int putereMagica){
        if(putereMagica<0){
            throw new IllegalArgumentException("Putere Magica cannot be less than 0");
        }
    }

    @Override
    public void afisare(){
        System.out.println("Vrajitor afisare");
        System.out.println(this);
    }
}
