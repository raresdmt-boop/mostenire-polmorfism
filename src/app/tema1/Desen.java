package app.tema1;


import java.util.List;

public class Desen extends Vehicul{

    private List<Vehicul> vehicule;
    public Desen(List<Vehicul> vehicule){
        this.vehicule=vehicule;
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        for(Vehicul v:vehicule){
            v.translatare(x, y);
        }
    }
    @Override
    public Desen duplicare(){
        return new Desen(this.vehicule);
    }

    public List<Vehicul> getVehicule() {
        return vehicule;
    }
    public void setVehicule(List<Vehicul> vehicule) {
        this.vehicule = vehicule;
    }

    @Override
    public String toString() {
        StringBuffer sb=new StringBuffer();
        int i=0;
        for(;i<vehicule.size()-1;i++){
            sb.append(vehicule.get(i).toString()+"\n");
        }
        sb.append(vehicule.get(i).toString());
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        for(Vehicul v:vehicule){
            if(!v.equals(o)){
                return false;
            }
        }
        return true;
    }

}
