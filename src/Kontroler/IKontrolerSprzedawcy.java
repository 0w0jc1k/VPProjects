package Kontroler;

/** Usługi Kontrolera dla Sprzedawcy: każda operacja inicjuje jeden przypadek użycia. */
public interface IKontrolerSprzedawcy {

    public void wyszukanieSeansu();

    public void rezerwowanieMiejsc();

    public void anulowanieRezerwacji();

    public void sprzedawanieBiletow();

    public void sprzedawanieBiletowZRezerwacji();

    public void zwrocenieBiletu();
}
