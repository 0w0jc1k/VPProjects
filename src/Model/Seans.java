package Model;

/** Encja: seans filmowy. */
public class Seans {
    private String _id;
    private String _tytuł;
    private String _termin;
    private String _sala;
    private double _cenaPodstawowa;

    public Seans(String aId, String aTytuł, String aTermin, String aSala, double aCenaPodstawowa) {
        this._id = aId;
        this._tytuł = aTytuł;
        this._termin = aTermin;
        this._sala = aSala;
        this._cenaPodstawowa = aCenaPodstawowa;
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
