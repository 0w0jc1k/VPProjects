package Kontroler;

import java.util.Arrays;
import Model.IModelMultikina;
import Model.ModelMultikina;
import UrzadzeniaKasy.IUrzadzeniaKasy;

//Klasa główna: uruchamia system, testowo wykonujemy: PU04 Sprzedawanie biletów. 
public class SystemZarzadzaniaMultikinem {

    public static void main(String[] aArgs) {
        PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("Rozpoczęcie działania systemu");

        //Dane testowe dla operacji sprzedawania biletów (wprowadzane przez Sprzedawcę).
        String tytulSeansu = "Diuna";
        int[] numeryMiejsc = {5, 6};
        String rodzajZnizki = "studencka";
        PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("Dane testowe: seans '" + tytulSeansu
                + "', miejsca " + Arrays.toString(numeryMiejsc) + ", zniżka: " + rodzajZnizki + ".");

        IModelMultikina model = new ModelMultikina();
        //Symulacja urządzeń kasy. Warstwa urządzeń nie jest implementowana.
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

        IKontrolerSprzedawcy kontroler = new KontrolerSprzedawcy(model, urzadzenia);

        //Testowe wykonanie sprzedawania biletów.
        //Operacja jest jeszcze niezaimplementowana, więc wyjątek obsługujemy w miejscu wywołania.
        try {
            kontroler.sprzedawanieBiletow();
            PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("Sprzedawanie biletów zostało wykonane.");
        } catch (UnsupportedOperationException e) {
            PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji(
                    "Sprzedawanie biletów: operacja jeszcze niezaimplementowana.");
        }

        PrzekazanieInformacjiUzytkownikowi.przekazanieInformacji("Zakończenie działania systemu");
    }
}
