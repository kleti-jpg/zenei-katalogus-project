# Zenekiadvány-katalógus

Java alapú objektumorientált konzolalkalmazás zenei kiadványok (CD-albumok és bakelitlemezek) nyilvántartásához, ár szerinti rendezéséhez, hibakezeléssel és fájlba mentéssel.

## Projekt felépítése

- `modell`: `ZeneiKiadvany` absztrakt ősosztály, `CdAlbum`, `BakelitLemez`, valamint a `KiadvanyGyar` (Factory minta)
- `szolgaltatas`: `KatalogusKezelo` a katalógus kezeléséhez és alapár szerinti rendezéséhez
- `mentes`: `FajlKezelo` a kiadványok mentéséhez és betöltéséhez (`katalogus.dat`)
- `kivetel`: `ErvenytelenKiadvanyException` az érvénytelen adatok jelzésére
- `felulet`: `Main` belépési pont a konzolmenüvel
- `docs`: felhasználói történetek (`user-stories.md`) és UML osztálydiagram (`class-diagram.puml`)

## Tervezési minta és funkciók

- **Factory minta (`KiadvanyGyar`):** A kiadványok példányosítása típus (CD / bakelit) és bemeneti adatok alapján történik, az azonosítók kiosztásának és az alapvető validációnak a kezelésével.
- **Érvénytelen adatok kezelése:** Hibás bemenetek esetén `ErvenytelenKiadvanyException` jelzi a problémát, megakadályozva érvénytelen rekordok felvételét.
- **Perzisztencia és rendezés:** A katalógus listázható, alapár szerint rendezhető, valamint elmenthető és újraindításkor visszatölthető.

## Futtatás

A programot a Main osztályból kell elindítani.


