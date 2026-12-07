package Kontroler;

/** Usługa rejestrowania zmiany stanu miejsc (PU11). */
public interface IRejestratorStanuMiejsc {

    public void zarejestruj(String aSeans, int[] aMiejsca, String aNowyStan);
}
