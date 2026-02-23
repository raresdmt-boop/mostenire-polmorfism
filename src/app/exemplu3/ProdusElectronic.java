package app.exemplu3;

public class ProdusElectronic extends Produs{

    public int luniDeGarantie;

    public ProdusElectronic(String nume, double pret, int stoc, int luniDeGarantie){
        super(nume,pret,stoc);
        setLuniDeGarantie(luniDeGarantie);
    }
    public ProdusElectronic(String line){
        super(line);
        String[]props = line.split(",");
        setLuniDeGarantie(Integer.parseInt(props[4]));
    }

    @Override
    public String toString(){
        return super.toString()+","+getLuniDeGarantie();
    }

    public int getLuniDeGarantie() {
        return luniDeGarantie;
    }
    public void setLuniDeGarantie(int luniDeGarantie) {
        validateLuniDeGarantie(luniDeGarantie);
        this.luniDeGarantie = luniDeGarantie;
    }

    private void validateLuniDeGarantie(int luniDeGarantie){
        if(luniDeGarantie<0){
            throw new IllegalArgumentException("Luni de garantie cannot be negative.");
        }

    }
}
