package modell;

import kivetel.ErvenytelenKiadvanyException;
public class KiadvanyGyar {

    private static int kovetkezoId= 1;

    public static ZeneiKiadvany letrehoz(String tipus,String eloado,String cim, double alapar,int kiadasEve){
        ZeneiKiadvany ujLemez;
        if (tipus.equalsIgnoreCase("CD")) {
            ujLemez = new CdAlbum(eloado, cim, alapar, kiadasEve);
        } else if (tipus.equalsIgnoreCase("BAKELIT")) {
            ujLemez = new BakelitLemez(eloado, cim, alapar, kiadasEve);
        } else {
            throw new ErvenytelenKiadvanyException("Csak CD vagy BAKELIT gyártható!");
        }

        ujLemez.setId(kovetkezoId);
        kovetkezoId++;
        return ujLemez;
    }
    public static void frissitKovetkezoId(java.util.List<ZeneiKiadvany> lemezek) {
        int maxId = 0;
        for (ZeneiKiadvany lemez : lemezek) {
            if (lemez.getId() > maxId) {
                maxId = lemez.getId();
            }
        }
        kovetkezoId = maxId + 1;
    }
}


