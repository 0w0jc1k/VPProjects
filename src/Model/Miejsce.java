package Model;

/** Podstawowe miejsce na sali (liść kompozytu, obiekt opakowywany przez dekoratory). */
public class Miejsce implements IMiejsce {
    private int _numer;
    private String _rząd;

    public Miejsce(int aNumer, String aRząd) {
        this._numer = aNumer;
        this._rząd = aRząd;
    }

    public boolean czyDostepne() {
        throw new UnsupportedOperationException();
    }

    public int[] dajNumery() {
        throw new UnsupportedOperationException();
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
