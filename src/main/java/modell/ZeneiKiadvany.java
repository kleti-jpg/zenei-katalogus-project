package modell;

import java.io.Serializable;
import kivetel.ErvenytelenKiadvanyException;

public abstract class ZeneiKiadvany implements Serializable{
    private String eloado;
    private String cim;
    private double alapar;
    private int kiadasEve;
    private int id;



    public ZeneiKiadvany(String eloado, String cim,double alapar,int kiadasEve){
        if (eloado == null || eloado.trim().isEmpty() || cim == null ||cim.trim().isEmpty()){
            throw new ErvenytelenKiadvanyException("Az előadó és a cím megadása kötelező");
        }
        if(alapar<=0) {
            throw new ErvenytelenKiadvanyException("Az alapár nem lehet negatív vagy 0!");
        }
        if(kiadasEve < 1900 || kiadasEve > 2026){
            throw new ErvenytelenKiadvanyException("Érvényes kiadási évet adjon meg!");
        }

        this.eloado=eloado;
        this.cim=cim;
        this.alapar=alapar;
        this.kiadasEve=kiadasEve;
    }

    public String getEloado(){
        return this.eloado;
    }

    public String getCim(){
        return this.cim;
    }
    public double getAlapar(){
        return this.alapar;
    }
    public int getKiadasEve(){
        return this.kiadasEve;
    }
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return this.id;
    }


    public abstract double gyujtoidaraberteke();

    @Override
    public String toString() {
        return "[" + id + "] " + eloado + " - " + cim + " (" + kiadasEve + ") | Alapár: " + alapar + " Ft | Gyűjtői érték: " + gyujtoidaraberteke() + " Ft";
    }
}
