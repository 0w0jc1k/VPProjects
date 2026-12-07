package Kontroler;

import Model.IModelMultikina;
import UrzadzeniaKasy.IUrzadzeniaKasy;

/**
 * Wzorzec Fasada: graniczna klasa komponentu Kontroler dla Sprzedawcy.
 * Widok zna tylko interfejs IKontrolerSprzedawcy, a każda operacja uruchamia jeden przypadek użycia.
 */
public class KontrolerSprzedawcy implements IKontrolerSprzedawcy {
    protected IModelMultikina _model;
    protected IUrzadzeniaKasy _urzadzenia;
    private NaliczenieZnizki _znizki;
    private IRejestratorStanuMiejsc _rejestrator;

    public KontrolerSprzedawcy(IModelMultikina aModel, IUrzadzeniaKasy aUrzadzenia) {
        this._model = aModel;
        this._urzadzenia = aUrzadzenia;
        // Łańcuch zobowiązań zniżek: najpierw zniżka studencka, potem ulgowa.
        Znizka studencka = new ZnizkaStudencka();
        studencka.ustawNastepne(new ZnizkaUlgowa());
        this._znizki = new NaliczenieZnizki(studencka);
        // Numer stanowiska kasy jest na tym etapie stały (stanowisko 1 z 3).
        this._rejestrator = new RejestratorStanuMiejsc(aModel, 1);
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
