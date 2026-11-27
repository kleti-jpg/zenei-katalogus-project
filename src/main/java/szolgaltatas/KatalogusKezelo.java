package szolgaltatas;


import modell.ZeneiKiadvany;
import java.util.ArrayList;
import  java.util.List;

public class KatalogusKezelo {
    private List<ZeneiKiadvany> lemezek;
    public KatalogusKezelo(){
        this.lemezek = new ArrayList<>();
    }
    public void hozzaad(ZeneiKiadvany lemez){
        this.lemezek.add(lemez);
    }
    public List<ZeneiKiadvany> getLemezek(){
        return this.lemezek;
    }
    public void rendezArszerint(){
        this.lemezek.sort((lemez1,lemez2) ->Double.compare(lemez1.getAlapar(),lemez2.getAlapar()));
    }
    public void setLemezek(List<ZeneiKiadvany> lemezek) {
        this.lemezek = lemezek;
    }
}
