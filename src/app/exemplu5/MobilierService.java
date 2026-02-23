package app.exemplu5;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MobilierService {

    private final List<Mobilier> mobilierList;
    private final File mobilierFile;

    public MobilierService() {
        mobilierList = new ArrayList<>();
        mobilierFile = new File("C:\\mycode\\mostenire-polimorfism\\Teorie-mostenire-polimorfism\\src\\app\\exemplu5\\mobilier.txt");
        loadMobilier();
    }

    private void loadMobilier() {
        try{
            Scanner sc = new Scanner(mobilierFile);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if(parts[0].equals("DULAP")){
                    try{
                        mobilierList.add(new Dulap(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
                if(parts[0].equals("FOTOLIU")) {
                    try{
                        mobilierList.add(new Fotoliu(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
            }
        }catch( Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void showMobilier() {
        for (Mobilier mobilier : mobilierList) {
            if(mobilier instanceof Dulap){
                Dulap dulap = (Dulap) mobilier;
                System.out.println(dulap);
            };
        }
    }
}
