package Model;

/** Metoda wytwórcza: tworzy miejsce o odpowiednim stanie (wolne, zarezerwowane, sprzedane). */
public interface IFabrykaMiejsca {

    public IMiejsce utwórzMiejsce(String aOpis);
}
