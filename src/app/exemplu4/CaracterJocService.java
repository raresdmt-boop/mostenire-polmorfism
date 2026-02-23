package app.exemplu4;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CaracterJocService {

    private final List<CaracterJoc> caracterJocList;
    private final File caracterJocFile;

    public CaracterJocService(){
        caracterJocList=new ArrayList<CaracterJoc>();
        caracterJocFile=new File("C:\\mycode\\mostenire-polimorfism\\Teorie-mostenire-polimorfism\\src\\app\\exemplu4\\caracterJoc.txt");
        loadCaracterJoc();
    }

    public void showCaracter(){
        for(CaracterJoc caracterJoc:caracterJocList){
            if(caracterJoc instanceof Arcas){
                Arcas ac=(Arcas)caracterJoc;
                System.out.println(ac);
            }
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        int i=0;
        for(;i<caracterJocList.size();i++){
            if(caracterJocList.get(i) instanceof Arcas){
                Arcas ac = (Arcas)caracterJocList.get(i);
                sb.append(ac.toString()+"\n");
            }
            if(caracterJocList.get(i) instanceof Vrajitor){
                Vrajitor v = (Vrajitor)caracterJocList.get(i);
                sb.append(v.toString()+"\n");
            }
        }
        if(caracterJocList.get(i) instanceof Arcas){
            Arcas a = (Arcas)caracterJocList.get(i);
            sb.append(a.toString());
        }
        if(caracterJocList.get(i) instanceof Vrajitor){
            Vrajitor v = (Vrajitor)caracterJocList.get(i);
            sb.append(v.toString());
        }
        return sb.toString();
    }

    public void loadCaracterJoc(){
        try{
            Scanner sc=new Scanner(caracterJocFile);
            while(sc.hasNextLine()){
                String line=sc.nextLine();
                String[] props=line.split(",");
                if(props[0].equals("ARCAS")) {
                    try {
                        caracterJocList.add(new Arcas(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }else if(props[0].equals("VRAJITOR")) {
                    try {
                        caracterJocList.add(new Vrajitor(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
