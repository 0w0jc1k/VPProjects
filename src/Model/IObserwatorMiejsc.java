package Model;

/** Obserwator zmian stanu miejsc (PU11). */
public interface IObserwatorMiejsc {

    public void aktualizuj(String aIdSeansu, int aMiejsce, String aStaryStan, String aNowyStan, int aStanowisko);
}
