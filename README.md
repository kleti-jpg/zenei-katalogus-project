# Zenei Gyűjtemény és Katalógus Kezelő Rendszer
## A projekt célja
**Kinek készült?** Zenerajongóknak, gyűjtőknek és lemezboltoknak, akik fizikai hanghordozókat (CD-ket és bakelitlemezeket) gyűjtenek.
* **Milyen problémát old meg?** A különböző kiadások (pl. első nyomású CD-k, limitált színes bakelitek) nyilvántartása és pontos értékbecslése papíron vagy fejben nehézkes. Ez a program egy helyen tartja a gyűjteményt, automatikusan számolja az értéküket, ellenőrzi a hibás adatokat, és el is menti a lemezeket, hogy a program bezárása után se vesszenek el.

## Mappák és Csomagok (Packages)
A kód a tiszta felelősségi körök érdekében külön csomagokba van rendezve:
* **`modell`**: Itt található az absztrakt ősosztály (`ZeneiKiadvany`), a gyerekosztályok (`CdAlbum`, `BakelitLemez`), valamint a gyár (`KiadvanyGyar`), ami az objektumokat létrehozza.
* **`kivetel`**: A saját hibakezelő osztályunk (`ErvenytelenKiadvanyAdatException`), ami akkor lép működésbe, ha valaki pl. negatív árat ad meg.
* **`szolgaltatas`**: A katalógus kezelő (`KatalogusKezelo`), ami a listát tárolja, és felel a keresésért, szűrésért meg a sorbarendezésért.
* **`mentes`**: A fájlkezelő, ami felel az adatok lemezre írásáért és betöltéséért.
* **`felulet`**: A konzolos menü és a `Main` osztály, amin keresztül a felhasználó irányítja a programot.

## Használt Tervezési Minta (Design Pattern)
* **Factory Pattern (`KiadvanyGyar`):** A gyár minta gondoskodik arról, hogy az új lemezek létrehozása biztonságos legyen. Ellenőrzi az adatokat, és automatikusan ad egyedi sorszámot (ID-t) minden új tételnek.