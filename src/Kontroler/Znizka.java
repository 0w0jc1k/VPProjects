package Kontroler;

/**
 * Wzorzec Łańcuch zobowiązań (PU06): każde ogniwo sprawdza, czy obsługuje dany rodzaj zniżki;
 * jeśli nie, przekazuje żądanie następnemu ogniwu.
 */
public abstract class Znizka {
    private Znizka _nastepne;

    /** Dołącza następne ogniwo łańcucha i je zwraca (można budować łańcuch w jednej linii). */
    public Znizka ustawNastepne(Znizka aOgniwo) {
        this._nastepne = aOgniwo;
        return aOgniwo;
    }

    public double obliczCene(String aRodzaj, double aCena) {
        throw new UnsupportedOperationException();
    }

    protected abstract boolean czyObsluguje(String aRodzaj);

    protected abstract double cenaPoZnizce(double aCena);
}
