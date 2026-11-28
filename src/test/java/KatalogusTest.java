import kivetel.ErvenytelenKiadvanyException;
import modell.BakelitLemez;
import modell.CdAlbum;
import modell.KiadvanyGyar;
import modell.ZeneiKiadvany;
import org.junit.jupiter.api.Test;
import szolgaltatas.KatalogusKezelo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KatalogusTest {

    @Test
    void gyarCdEsBakelitLetrehozas() {
        ZeneiKiadvany cd = KiadvanyGyar.letrehoz("CD", "Travis Scott", "Rodeo", 5000.0, 2015);
        ZeneiKiadvany bakelit = KiadvanyGyar.letrehoz("BAKELIT", "Pink Floyd", "The Wall", 10000.0, 1979);

        assertInstanceOf(CdAlbum.class, cd);
        assertInstanceOf(BakelitLemez.class, bakelit);
        assertTrue(bakelit.gyujtoidaraberteke() > bakelit.getAlapar());
        assertEquals(5000.0, cd.gyujtoidaraberteke());
    }

    @Test
    void ervenytelenAdatraKiveteltDob() {
        assertThrows(ErvenytelenKiadvanyException.class, () ->
                KiadvanyGyar.letrehoz("KAZETTA", "Előadó", "Cím", 3000.0, 2020)
        );
        assertThrows(ErvenytelenKiadvanyException.class, () ->
                KiadvanyGyar.letrehoz("CD", "", "Cím", 3000.0, 2020)
        );
    }

    @Test
    void katalogusRendezesAlaparSzerint() {
        KatalogusKezelo katalogus = new KatalogusKezelo();
        ZeneiKiadvany draga = KiadvanyGyar.letrehoz("CD", "A", "Draga", 9000.0, 2020);
        ZeneiKiadvany olcso = KiadvanyGyar.letrehoz("CD", "B", "Olcso", 3000.0, 2020);

        katalogus.hozzaad(draga);
        katalogus.hozzaad(olcso);
        katalogus.rendezArszerint();

        List<ZeneiKiadvany> lista = katalogus.getLemezek();
        assertEquals(3000.0, lista.get(0).getAlapar());
        assertEquals(9000.0, lista.get(1).getAlapar());
    }
}
