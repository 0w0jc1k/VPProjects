package Model;

/** Obserwator: udostępnia aktualny stan miejsc wszystkim stanowiskom (PU11, N03). */
public class PublikatorStanuMiejsc implements IObserwatorMiejsc {
    private java.util.Vector<String> _stanySal = new java.util.Vector<String>();

    public void aktualizuj(String aIdSeansu, int aMiejsce, String aStaryStan, String aNowyStan, int aStanowisko) {
        throw new UnsupportedOperationException();
    }
}
