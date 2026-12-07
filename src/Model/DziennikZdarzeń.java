package Model;

/** Obserwator: zapisuje w dzienniku zdarzeń (przez DAO) każdą zmianę stanu miejsca (PU11, F11, N09). */
public class DziennikZdarzeń implements IObserwatorMiejsc {
    private IDAOMiejsc _dao;

    public DziennikZdarzeń(IDAOMiejsc aDao) {
        this._dao = aDao;
    }

    public void aktualizuj(String aIdSeansu, int aMiejsce, String aStaryStan, String aNowyStan, int aStanowisko) {
        throw new UnsupportedOperationException();
    }
}
