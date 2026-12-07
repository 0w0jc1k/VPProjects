package Model;

/** Encja: rezerwacja miejsc na seans. */
public class Rezerwacja {
    private String _id;
    private String _idSeansu;
    private int[] _numeryMiejsc;
    private Klient _klient;

    public Rezerwacja(String aId, String aIdSeansu, int[] aNumeryMiejsc, Klient aKlient) {
        this._id = aId;
        this._idSeansu = aIdSeansu;
        this._numeryMiejsc = aNumeryMiejsc;
        this._klient = aKlient;
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
