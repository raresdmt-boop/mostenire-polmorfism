package app.tema3;

import java.util.List;

public class Orchestra extends Instrument{

    private List<Instrument> instrumentsList;

    public Orchestra(List<Instrument> instrumentsList) {
        setInstrumentsList(instrumentsList);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        for(Instrument i:instrumentsList){
            i.translatare(x,y);
        }
    }
    @Override
    public Orchestra duplicare(){
        return new Orchestra(instrumentsList);
    }

    public List<Instrument> getInstrumentsList() {
        return instrumentsList;
    }
    public void setInstrumentsList(List<Instrument> instrumentsList) {
        this.instrumentsList = instrumentsList;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        int i=0;
        for(;i<instrumentsList.size()-1;i++){
            sb.append(instrumentsList.get(i).toString()+"\n");
        }
        sb.append(instrumentsList.get(i).toString());
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj) {
        for(Instrument  instrument:instrumentsList){
            if(!instrument.equals(obj)){
                return false;
            }
        }
        return true;
    }

}
