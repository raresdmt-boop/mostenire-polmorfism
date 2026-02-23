package app.exemplu6;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AngajatService {

    private final List<Angajat> angajatiList;
    private final File angajatiFile;

    public AngajatService(){
        angajatiList = new ArrayList<Angajat>();
        angajatiFile = new File("C:\\mycode\\mostenire-polimorfism\\Teorie-mostenire-polimorfism\\src\\app\\exemplu6\\angajati.txt");
        loadAngajati();
    }

    public void showAngajati(){
        for(Angajat angajat : angajatiList){
            if(angajat instanceof Manager){
                Manager manager = (Manager) angajat;
                System.out.println(manager);
            }
            if(angajat instanceof Programator){
                Programator programator = (Programator) angajat;
                System.out.println(programator);
            }
        }
    }

    @Override
    public String toString(){
        StringBuilder sb=new StringBuilder();
        int i=0;
        for(;i<angajatiList.size();i++){
            Angajat angajat=angajatiList.get(i);
            if(angajat instanceof Manager){
                Manager manager= (Manager)angajat;
                sb.append(manager.toString());
            }
            if(angajat instanceof Programator){
                Programator programator= (Programator)angajat;
                sb.append(programator.toString());
            }
        }
        Angajat angajat = angajatiList.get(i);
        if(angajat instanceof Manager){
            Manager manager= (Manager)angajat;
            sb.append(manager.toString());
        }
        if(angajat instanceof Programator){
            Programator programator= (Programator)angajat;
            sb.append(programator.toString());
        }
        return sb.toString();
    }

    private void loadAngajati(){
        try{
            Scanner sc = new Scanner(angajatiFile);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] props = line.split(",");
                if(props[0].equals("MANAGER")){
                    try{
                        angajatiList.add(new Manager(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
                if(props[0].equals("PROGRAMATOR")){
                    try{
                        angajatiList.add(new Programator(line));
                    }catch(Exception e){
                        System.out.println(e.getMessage());
                    }
                }
            }
        }catch(Exception e){
            System.out.print(e.getMessage());
        }
    }

    public void afisareAll(){
        for(Angajat angajat : angajatiList){
            angajat.afisare();
        }
    }

}
