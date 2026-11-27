package modell;

public class BakelitLemez extends ZeneiKiadvany{
    public BakelitLemez(String eloado, String cim,double alapar,int kiadasEve){
        super(eloado,cim,alapar,kiadasEve);
    }

    @Override
    public double gyujtoidaraberteke(){
        int kora = 2026 - getKiadasEve();
        double erteknovekedes = getAlapar() * 0.05 * kora;
        return getAlapar() + erteknovekedes;
    }
}
