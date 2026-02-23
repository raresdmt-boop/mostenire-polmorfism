package app.exemplu3;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProdusService {

    private final List<Produs> produseList;
    private final File produseFile;

    public ProdusService(){
        produseList = new ArrayList<>();
        produseFile = new File("C:\\mycode\\mostenire-polimorfism\\Teorie-mostenire-polimorfism\\src\\app\\exemplu3\\produse.txt");
        loadProduse();
    }

    public void showProduse(){
        for(Produs p : produseList){
            if(p instanceof ProdusElectronic){
                System.out.println(p);
            }
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        int i=0;
        for(;i<produseList.size();i++){
            if(produseList.get(i) instanceof ProdusAlimentar){
               ProdusAlimentar pA = (ProdusAlimentar)produseList.get(i);
               sb.append(pA.toString()+"\n");
            }
            if(produseList.get(i) instanceof ProdusElectronic){
                ProdusElectronic pE = (ProdusElectronic)produseList.get(i);
                sb.append(pE.toString()+"\n");
            }
        }
        if(produseList.get(i) instanceof ProdusAlimentar){
            ProdusAlimentar pA = (ProdusAlimentar)produseList.get(i);
            sb.append(pA.toString());
        }
        if(produseList.get(i) instanceof ProdusElectronic){
            ProdusElectronic pE = (ProdusElectronic)produseList.get(i);
            sb.append(pE.toString());
        }
        return sb.toString();
    }

    public void loadProduse(){
        try {
            Scanner sc = new Scanner(produseFile);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] props = line.split(",");
                if(props[0].equals("ALIMENTAR")){
                    try{
                        produseList.add(new ProdusAlimentar(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }else if(props[0].equals("ELECTRONIC")){
                    try{
                        produseList.add(new ProdusElectronic(line));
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
