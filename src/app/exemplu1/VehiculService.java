package app.exemplu1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VehiculService {

    private final List<Vehicul> vehiculsList;
    private File vehiculeFile;

    public VehiculService(){
        vehiculsList = new ArrayList<Vehicul>();
        vehiculeFile = new File("C:\\mycode\\mostenire-polimorfism\\Teorie-mostenire-polimorfism\\src\\app\\vehicule.txt");
        loadVehiculs();
    }

    public void showList(){
        for(Vehicul v : vehiculsList){

            if(v instanceof Avion){
                Avion av = (Avion)v;
                av.eusuntAvion();
            }
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        int i=0;
        for(;i<vehiculsList.size();i++){
            if(vehiculsList.get(i) instanceof Avion){
                Avion av =  (Avion)vehiculsList.get(i);
                sb.append(av.toString()+"\n");
            }
            if(vehiculsList.get(i) instanceof Masina){
                Masina masina = (Masina)vehiculsList.get(i);
                sb.append(masina.toString()+"\n");
            }
        }
        if(vehiculsList.get(i) instanceof Avion){
            Avion av =  (Avion)vehiculsList.get(i);
            sb.append(av.toString());
        }
        if(vehiculsList.get(i) instanceof Masina){
            Masina masina = (Masina)vehiculsList.get(i);
            sb.append(masina.toString());
        }

        return sb.toString();
    }

    private void loadVehiculs(){
        try {
            Scanner sc = new Scanner(vehiculeFile);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] lineSplit = line.split(",");

                if (lineSplit[0].equals("AVION")) {
                    try {
                        vehiculsList.add(new Avion(line));
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                if (lineSplit[0].equals("MASINA")) {
                    try {
                        vehiculsList.add(new Masina(line));
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (FileNotFoundException e){
            throw new RuntimeException(e);
        }
    }

}
