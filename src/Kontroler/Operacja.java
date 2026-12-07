package Kontroler;

/**
 * Wzorzec Metoda szablonowa nr 2: wspólny algorytm operacji na urządzeniu kasy
 * (wyślij do urządzenia, odnotuj sukces albo pokaż błąd i ewentualnie ponów - PU05, PU10).
 */
public abstract class Operacja {

    public Operacja() {
    }

    /** Metoda szablonowa. Zwraca true, gdy operacja na urządzeniu się powiodła. */
    public boolean wykonaj() {
        throw new UnsupportedOperationException();
    }

    protected abstract boolean wyslijDoUrzadzenia();

    protected abstract void odnotujSukces();

    protected abstract String komunikatBledu();

    /** Decyzja Sprzedawcy o ponowieniu operacji po błędzie urządzenia. */
    private boolean czyPonownie() {
        throw new UnsupportedOperationException();
    }
}
