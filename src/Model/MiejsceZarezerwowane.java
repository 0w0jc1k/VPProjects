package Model;

/** Dekorator: miejsce zarezerwowane (dodaje datę rezerwacji). */
public class MiejsceZarezerwowane extends DekoratorMiejsca {
    private String _dataRezerwacji;

    public MiejsceZarezerwowane(IMiejsce aMiejsce, String aDataRezerwacji) {
        super(aMiejsce);
        this._dataRezerwacji = aDataRezerwacji;
    }

    public boolean czyDostepne() {
        throw new UnsupportedOperationException();
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
