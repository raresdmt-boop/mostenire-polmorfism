package app.tema2;

public class Schiuri extends Echipament {

    private Punct punct;
    private String lame;
    private String legaturi;

    public Schiuri(Punct punct,String lame,String legaturi){
        setPunct(punct);
        setLame(lame);
        setLegaturi(legaturi);
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }
    @Override
    public void translatare(int x, int y){
        punct.translatare(x,y);
    }
    @Override
    public Schiuri duplicare(){
        return new Schiuri(punct,lame,legaturi);
    }


    public Punct getPunct() {
        return punct;
    }
    public void setPunct(Punct punct) {
        this.punct = punct;
    }
    public String getLame() {
        return lame;
    }
    public void setLame(String lame) {
        this.lame = lame;
    }
    public String getLegaturi() {
        return legaturi;
    }
    public void setLegaturi(String legaturi) {
        this.legaturi = legaturi;
    }

    @Override
    public String toString() {
        return getPunct() + " " + getLame() + " " + getLegaturi();
    }
    @Override
    public boolean equals(Object o) {
        return ((Schiuri)o).getPunct().equals(this.getPunct()) && ((Schiuri)o).getLame().equals(this.getLame())
                && ((Schiuri)o).getLegaturi().equals(this.getLegaturi());
    }

}
