package app;


import app.tema3.*;

import java.util.ArrayList;
import java.util.List;

//todo:mostenire->extindere is-a?
// fotoliu->scaun
// vehicul->masina
//        ->avion
//        -->barca
// Implicatii mostenire class B extends A{}
// A baza  superclasa   B derivata sau subclasa
// ->cand instantiem o derivata trbuie sa apelam constructorul bazei
// -->cuvantul cheie super-> putem apela constructorul bazei
//                     -->putem accesa mebrii public si protected ale bazei
// -->orice derivata are acces la campurile public sau protected ale bazei
// -->orice baza poate fi referinta pentru derivata
// -->baza nu are acces la campurile derivatei
// Conversia
//   A y=(B)x ->upocasting
//   B x= B(y) unde  y este un A SE NUMESTE downcasting
//  =================POLIMORFISM===============
public class Application {

    static void main() {

        Punct p1 = new Punct(5, 6);
        Punct p2 = new Punct(1, 4);
        Punct p3 = new Punct(2, 3);

        List<Instrument> instrumentsList = new ArrayList<>();

        Pian pian1 = new Pian(p1, 84, 51);
        Saxofon saxofon1 = new Saxofon(p2, 22, 34, "jazz");
        Chitara chitara1 = new Chitara(p3, 6, "lemn");

        instrumentsList.add(pian1);
        instrumentsList.add(saxofon1);
        instrumentsList.add(chitara1);

        Orchestra or = new Orchestra(instrumentsList);

        or.afisare();
        or.translatare(1, 2);
        or.afisare();

        Orchestra or2 = or.duplicare();
        or2.afisare();

    }


}
