package modell;

public class CdAlbum extends ZeneiKiadvany{
    public CdAlbum(String eloado,String cim,double alapar,int kiadasEve){
        super(eloado,cim,alapar,kiadasEve);
    }
    @Override
    public double gyujtoidaraberteke(){
        return getAlapar();
    }
}
