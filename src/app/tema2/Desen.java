package app.tema2;

import java.util.List;

public class Desen extends Echipament {

    private List<Echipament> echipamentList;

    public Desen(List<Echipament> echipamentList){
        setEchipamentList(echipamentList);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        for(Echipament e:getEchipamentList()){
            e.translatare(x,y);
        }
    }
    @Override
    public Desen duplicare(){
        return new Desen(getEchipamentList());
    }

    public List<Echipament> getEchipamentList(){
        return this.echipamentList;
    }
    public void setEchipamentList(List<Echipament> echipamentList){
        this.echipamentList = echipamentList;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        int i = 0;
        for (; i < echipamentList.size() - 1; i++) {
            sb.append(echipamentList.get(i).toString()+"\n");
        }
        sb.append(echipamentList.get(i).toString());
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj) {
        return ((Desen)obj).echipamentList.equals(this.echipamentList);
    }

}

