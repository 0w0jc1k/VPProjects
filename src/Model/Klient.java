package Model;

/** Encja: klient multikina. */
public class Klient {
    private String _id;
    private String _imię;
    private String _nazwisko;
    private String _kontakt;

    public Klient(String aId, String aImię, String aNazwisko, String aKontakt) {
        this._id = aId;
        this._imię = aImię;
        this._nazwisko = aNazwisko;
        this._kontakt = aKontakt;
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
