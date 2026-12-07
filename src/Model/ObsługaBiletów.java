package Model;

/** Obsługa biletów, płatności i zniżek; korzysta z danych przez IDAOBiletów. */
public class ObsługaBiletów {
    private IDAOBiletów _dao;
    private java.util.Vector<Bilet> _bilety;

    public ObsługaBiletów(IDAOBiletów aDao) {
        this._dao = aDao;
        this._bilety = new java.util.Vector<Bilet>();
    }

    public double pobierzCene(String aIdSeansu) {
        throw new UnsupportedOperationException();
    }

    public String zapiszPlatnosc(double aCena) {
        throw new UnsupportedOperationException();
    }

    public String zapiszBilet(String aIdSeansu, int aMiejsce, double aCena, String aRodzajZnizki, String aIdRezerwacji) {
        throw new UnsupportedOperationException();
    }

    public String pobierzBilet(String aNumer) {
        throw new UnsupportedOperationException();
    }

    public boolean czyMoznaZwrocic(String aNumer) {
        throw new UnsupportedOperationException();
    }

    public boolean oznaczZwrot(String aNumer) {
        throw new UnsupportedOperationException();
    }

    public void odnotujWydruk(String aNumer) {
        throw new UnsupportedOperationException();
    }

    public double pobierzWysokoscZnizki(String aRodzajZnizki) {
        throw new UnsupportedOperationException();
    }
}
