package Kontroler;

import Model.IModelMultikina;
import UrzadzeniaKasy.IUrzadzeniaKasy;

/** Wzorzec Fasada: kontroler Kierownika; ma uprawnienia Sprzedawcy i dodatkowo zarządza repertuarem i klientami. */
public class KontrolerKierownikaMultikina extends KontrolerSprzedawcy implements IKontrolerKierownikaMultikina {

    public KontrolerKierownikaMultikina(IModelMultikina aModel, IUrzadzeniaKasy aUrzadzenia) {
        super(aModel, aUrzadzenia);
    }

    public void zarzadzanieRepertuarem() {
        throw new UnsupportedOperationException();
    }

    public void zarzadzanieDanymiKlientow() {
        throw new UnsupportedOperationException();
    }

    public void wyszukanieSeansu() {
        throw new UnsupportedOperationException();
    }

    public void rezerwowanieMiejsc() {
        throw new UnsupportedOperationException();
    }

    public void anulowanieRezerwacji() {
        throw new UnsupportedOperationException();
    }

    public void sprzedawanieBiletow() {
        throw new UnsupportedOperationException();
    }

    public void sprzedawanieBiletowZRezerwacji() {
        throw new UnsupportedOperationException();
    }

    public void zwrocenieBiletu() {
        throw new UnsupportedOperationException();
    }
}
