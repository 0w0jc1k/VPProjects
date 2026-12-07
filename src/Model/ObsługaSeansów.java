package Model;

/** Obsługa seansów (repertuaru); korzysta z danych tylko przez IDAOSeansów. */
public class ObsługaSeansów {
    private IDAOSeansów _dao;
    private java.util.Vector<Seans> _seanse;

    public ObsługaSeansów(IDAOSeansów aDao) {
        this._dao = aDao;
        this._seanse = new java.util.Vector<Seans>();
    }

    public String[] znajdzSeanse(String aTytul) {
        throw new UnsupportedOperationException();
    }

    public String[] pobierzRepertuar() {
        throw new UnsupportedOperationException();
    }

    public boolean czySalaWolna(int aNrSali, String aTermin) {
        throw new UnsupportedOperationException();
    }

    public String dodajSeans(String[] aDane) {
        throw new UnsupportedOperationException();
    }

    public boolean zmienSeans(String aIdSeansu, String[] aDane) {
        throw new UnsupportedOperationException();
    }

    public boolean usunSeans(String aIdSeansu) {
        throw new UnsupportedOperationException();
    }
}
