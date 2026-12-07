package Model;

/** Obsługa rezerwacji; korzysta z danych przez IDAORezerwacji. */
public class ObsługaRezerwacji {
    private java.util.Vector<Rezerwacja> _rezerwacje;
    private IDAORezerwacji _dao;

    public ObsługaRezerwacji(IDAORezerwacji aDao) {
        this._dao = aDao;
        this._rezerwacje = new java.util.Vector<Rezerwacja>();
    }

    public String dodajRezerwacje(String aIdSeansu, int[] aMiejsca, String aDaneKlienta) {
        throw new UnsupportedOperationException();
    }

    public String znajdzRezerwacje(String aRezer) {
        throw new UnsupportedOperationException();
    }

    public boolean usunRezerwacje(String aIdRezerwacji) {
        throw new UnsupportedOperationException();
    }
}
