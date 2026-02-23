package app.exemplu2;

import javax.xml.catalog.Catalog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnimaleService {

    private final List<Animale> animaleList;
    private File animaleFile;

    public AnimaleService(){
        animaleList = new ArrayList<>();
        animaleFile = new File("C:\\mycode\\mostenire-polimorfism\\Teorie-mostenire-polimorfism\\src\\app\\exemplu2\\animale.txt");
        loadAnimale();
    }

    public void showAnimale(){
        for(Animale a:animaleList){
            System.out.println(a);
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        int i=0;
        for (;i<animaleList.size();i++){
            if (animaleList.get(i) instanceof Cal) {
                Cal  cal = (Cal) animaleList.get(i);
                sb.append(cal.toString()+"\n");
            }
            if (animaleList.get(i) instanceof Pisica){
                Pisica pisica = (Pisica) animaleList.get(i);
                sb.append(pisica.toString()+"\n");
            }
        }
        if(animaleList.get(i) instanceof Pisica){
            Pisica pisica = (Pisica) animaleList.get(i);
            sb.append(pisica.toString());
        }
        if(animaleList.get(i) instanceof Cal){
            Cal  cal = (Cal) animaleList.get(i);
            sb.append(cal.toString());
        }
        return sb.toString();
    }

    private void loadAnimale(){
        try {
            Scanner sc = new Scanner(animaleFile);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] props = line.split(",");
                if(props[0].equals("CAL")){
                    try{
                        animaleList.add(new Cal(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
                else if(props[0].equals("PISICA")){
                    try{
                        animaleList.add(new Pisica(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

}
