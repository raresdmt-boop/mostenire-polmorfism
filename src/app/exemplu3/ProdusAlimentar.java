package app.exemplu3;

public class ProdusAlimentar extends Produs{

    private String dataExpirare;

    public ProdusAlimentar(String nume, double pret, int stoc, String dataExpirare) {
        super(nume, pret, stoc);
        setDataExpirare(dataExpirare);
    }
    public ProdusAlimentar(String line){
        super(line);
        String[]props=line.split(",");
        setDataExpirare(props[4]);
    }

    @Override
    public String toString(){
        return super.toString()+","+getDataExpirare();
    }

    public String getDataExpirare() {
        return dataExpirare;
    }
    public void setDataExpirare(String dataExpirare) {
        validateDataExpirare(dataExpirare);
        this.dataExpirare = dataExpirare;
    }

    private void validateDataExpirare(String dataExpirare) {
        if(dataExpirare.length()<3){
            throw new IllegalArgumentException("Data de expirare too short");
        }
    }
}
