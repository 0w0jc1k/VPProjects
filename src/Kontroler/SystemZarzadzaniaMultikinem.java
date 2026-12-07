package Kontroler;

import java.util.Arrays;
import Model.IModelMultikina;
import Model.ModelMultikina;
import UrzadzeniaKasy.IUrzadzeniaKasy;

/** Klasa główna oprogramowania: uruchamia system i testowo wykonuje PU04 Sprzedawanie biletów. */
public class SystemZarzadzaniaMultikinem {

    /** Główna operacja programu (tryb tekstowy). */
    public static void main(String[] aArgs) {
        PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("System zarządzania multikinem rozpoczął działanie.");

        // 1) Dane testowe dla operacji przypadku użycia PU04 (wprowadzane przez Sprzedawcę).
        String tytulSeansu = "Diuna";
        int[] numeryMiejsc = {5, 6};
        String rodzajZnizki = "studencka";
        PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("Dane testowe: seans '" + tytulSeansu
                + "', miejsca " + Arrays.toString(numeryMiejsc) + ", zniżka: " + rodzajZnizki + ".");

        // 2) Utworzenie i połączenie części oprogramowania.
        // Komponent Model (fasada tworzy wewnątrz DAO, klasy Obsługa... i obserwatorów).
        IModelMultikina model = new ModelMultikina();
        // Symulacja urządzeń kasy (terminal i drukarka); warstwa urządzeń nie jest implementowana.
        IUrzadzeniaKasy urzadzenia = new IUrzadzeniaKasy() {
            public boolean przyjmijPlatnosc(double aCena) {
                PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("[terminal] płatność " + aCena + " zł");
                return true;
            }

            public boolean drukuj(String aBilet) {
                PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("[drukarka] bilet: " + aBilet);
                return true;
            }
        };
        // Komponent Kontroler: fasada Sprzedawcy.
        IKontrolerSprzedawcy kontroler = new KontrolerSprzedawcy(model, urzadzenia);

        // 3) Testowe wykonanie złożonego przypadku użycia z aktorem (Sprzedawca - PU04).
        // Operacja jest jeszcze niezaimplementowana, więc wyjątek obsługujemy w miejscu wywołania.
        try {
            kontroler.sprzedawanieBiletow();
            // 4) Wynik wykonania operacji.
            PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("PU04 Sprzedawanie biletów zostało wykonane.");
        } catch (UnsupportedOperationException e) {
            PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji(
                    "PU04 Sprzedawanie biletów: operacja jeszcze niezaimplementowana (UnsupportedOperationException).");
        }

        PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("System zarządzania multikinem zakończył działanie.");
    }
}
