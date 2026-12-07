package Model;

/** Encja: bilet na seans (stan: czy zwrócony i czy wydrukowany - PU07, PU10). */
public class Bilet {
    private String _numer;
    private String _idSeansu;
    private int _numerMiejsca;
    private double _cena;
    private String _rodzajZniżki;
    private boolean _zwrócony;
    private boolean _wydrukowany;

    public Bilet(String aNumer, String aIdSeansu, int aNumerMiejsca, double aCena, String aRodzajZniżki) {
        this._numer = aNumer;
        this._idSeansu = aIdSeansu;
        this._numerMiejsca = aNumerMiejsca;
        this._cena = aCena;
        this._rodzajZniżki = aRodzajZniżki;
        this._zwrócony = false;
        this._wydrukowany = false;
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
