package Model;

/** Obsługa danych klientów (PU09); korzysta z danych przez IDAOKlientów. */
public class ObsługaKlientów {
    private IDAOKlientów _dao;
    private java.util.Vector<Klient> _klienci;

    public ObsługaKlientów(IDAOKlientów aDao) {
        this._dao = aDao;
        this._klienci = new java.util.Vector<Klient>();
    }

    public String[] znajdzKlientow(String aKlient) {
        throw new UnsupportedOperationException();
    }

    public String[] pobierzKlientow() {
        throw new UnsupportedOperationException();
    }

    public String dodajKlienta(String[] aDane) {
        throw new UnsupportedOperationException();
    }

    public boolean zmienKlienta(String aIdKlienta, String[] aDane) {
        throw new UnsupportedOperationException();
    }

    public boolean usunKlienta(String aIdKlienta) {
        throw new UnsupportedOperationException();
    }
}
