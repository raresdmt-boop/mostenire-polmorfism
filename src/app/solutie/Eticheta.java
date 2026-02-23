package app.solutie;

public class Eticheta extends Dreptunghi{


    private String text;

    public Eticheta(Punct p1, Punct p2, String text) {
        super(p1, p2);
        this.text = text;
    }

    @Override
    public void afisare(){
        System.out.println(this);
    }

    @Override
    public Figura dublicare(){
        return new Eticheta(getP1(), getP2(), getText());
    }

    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return super.toString()+" "+this.text;
    }
    @Override
    public boolean equals(Object obj)    {
        return super.equals(obj) && ((Eticheta)obj).text.equals(this.text);
    }
}
