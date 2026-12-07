package Model;

/** Obsługa stanu miejsc na seansach; obserwowany w PU11 (Obserwator); korzysta z danych przez IDAOMiejsc. */
public class ObsługaMiejsc {
    private IDAOMiejsc _dao;
    private java.util.ArrayList<IObserwatorMiejsc> _obserwatorzy;

    public ObsługaMiejsc(IDAOMiejsc aDao) {
        this._dao = aDao;
        this._obserwatorzy = new java.util.ArrayList<IObserwatorMiejsc>();
    }

    public boolean czyMiejscaDostepne(String aIdSeansu, int[] aMiejsca) {
        throw new UnsupportedOperationException();
    }

    public boolean zmienStanMiejsc(String aIdSeansu, int[] aMiejsca, String aNowyStan, int aStanowisko) {
        throw new UnsupportedOperationException();
    }

    /** Rejestracja obserwatora (łączenie obiektów przy uruchomieniu). */
    public void dodajObserwatora(IObserwatorMiejsc aO) {
        this._obserwatorzy.add(aO);
    }

    public void usunObserwatora(IObserwatorMiejsc aO) {
        this._obserwatorzy.remove(aO);
    }

    private void powiadomObserwatorow(String aIdSeansu, int aMiejsce, String aStaryStan, String aNowyStan, int aStanowisko) {
        throw new UnsupportedOperationException();
    }

    public String pobierzStanSali(String aIdSeansu) {
        throw new UnsupportedOperationException();
    }
}
