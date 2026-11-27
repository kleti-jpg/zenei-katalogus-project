package mentes;

import modell.ZeneiKiadvany;
import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class FajlKezelo {

    private static final String FAJLNEV = "katalogus.dat";

    public static void ment(List<ZeneiKiadvany> lemezek) {
        try (ObjectOutputStream ki = new ObjectOutputStream(new FileOutputStream(FAJLNEV))) {
            ki.writeObject(lemezek);
        } catch (IOException e) {
            System.out.println("Mentési hiba: " + e.getMessage());
        }
    }

    public static List<ZeneiKiadvany> betolt() {
        try (ObjectInputStream be = new ObjectInputStream(new FileInputStream(FAJLNEV))) {
            return (List<ZeneiKiadvany>) be.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}