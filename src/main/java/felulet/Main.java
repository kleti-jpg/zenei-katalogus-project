package felulet;

import kivetel.ErvenytelenKiadvanyException;
import mentes.FajlKezelo;
import modell.KiadvanyGyar;
import modell.ZeneiKiadvany;
import szolgaltatas.KatalogusKezelo;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        KatalogusKezelo katalogus = new KatalogusKezelo();

        List<ZeneiKiadvany> betoltott = FajlKezelo.betolt();
        katalogus.setLemezek(betoltott);
        KiadvanyGyar.frissitKovetkezoId(betoltott);

        boolean fut = true;
        while (fut) {
            System.out.println("\n--- ZENEI KATALÓGUS ---");
            System.out.println("1. Új kiadvány hozzáadása");
            System.out.println("2. Katalógus listázása");
            System.out.println("3. Rendezés alapár szerint");
            System.out.println("4. Mentés és kilépés");
            System.out.print("Választás: ");

            String valasztas = scanner.nextLine();

            switch (valasztas) {
                case "1":
                    try {
                        System.out.print("Típus (CD / BAKELIT): ");
                        String tipus = scanner.nextLine();
                        System.out.print("Előadó: ");
                        String eloado = scanner.nextLine();
                        System.out.print("Cím: ");
                        String cim = scanner.nextLine();
                        System.out.print("Alapár (Ft): ");
                        double alapar = Double.parseDouble(scanner.nextLine());
                        System.out.print("Kiadás éve: ");
                        int ev = Integer.parseInt(scanner.nextLine());

                        ZeneiKiadvany uj = KiadvanyGyar.letrehoz(tipus, eloado, cim, alapar, ev);
                        katalogus.hozzaad(uj);
                        System.out.println("Sikeresen hozzáadva!");
                    } catch (ErvenytelenKiadvanyException e) {
                        System.out.println("Hiba: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Hiba: Az árnak és az évnek számnak kell lennie!");
                    }
                    break;

                case "2":
                    if (katalogus.getLemezek().isEmpty()) {
                        System.out.println("A katalógus jelenleg üres.");
                    } else {
                        for (ZeneiKiadvany lemez : katalogus.getLemezek()) {
                            System.out.println(lemez);
                        }
                    }
                    break;

                case "3":
                    katalogus.rendezArszerint();
                    System.out.println("Katalógus sorbarendezve alapár szerint!");
                    break;

                case "4":
                    FajlKezelo.ment(katalogus.getLemezek());
                    System.out.println("Mentés kész, viszlát!");
                    fut = false;
                    break;

                default:
                    System.out.println("Érvénytelen választás, 1 és 4 között adj meg számot!");
            }
        }
        scanner.close();
    }
}